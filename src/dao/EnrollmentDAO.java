package dao;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import models.Course;
import models.Enrollment;
import models.Student;

public class EnrollmentDAO {

    public List<Enrollment> findAll() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT e FROM Enrollment e ORDER BY e.enrollmentId",
                    Enrollment.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public boolean isDuplicateEnrollment(int studentId, int courseId) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            Long count = em.createQuery(
                    "SELECT COUNT(e) FROM Enrollment e "
                    + "WHERE e.student.studentId = :studentId "
                    + "AND e.course.courseId = :courseId",
                    Long.class
            )
                    .setParameter("studentId", studentId)
                    .setParameter("courseId", courseId)
                    .getSingleResult();

            return count > 0;

        } finally {
            em.close();
        }
    }

    public boolean isDuplicateEnrollmentForUpdate(int enrollmentId, int studentId, int courseId) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            Long count = em.createQuery(
                    "SELECT COUNT(e) FROM Enrollment e "
                    + "WHERE e.student.studentId = :studentId "
                    + "AND e.course.courseId = :courseId "
                    + "AND e.enrollmentId <> :enrollmentId",
                    Long.class
            )
                    .setParameter("studentId", studentId)
                    .setParameter("courseId", courseId)
                    .setParameter("enrollmentId", enrollmentId)
                    .getSingleResult();

            return count > 0;

        } finally {
            em.close();
        }
    }

    public boolean insertOne(Enrollment enrollment) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            if (isDuplicateEnrollment(enrollment.getStudentId(), enrollment.getCourseId())) {
                return false;
            }

            Student managedStudent = em.find(Student.class, enrollment.getStudentId());
            Course managedCourse = em.find(Course.class, enrollment.getCourseId());

            enrollment.setStudent(managedStudent);
            enrollment.setCourse(managedCourse);

            transaction.begin();
            em.persist(enrollment);
            transaction.commit();

            return true;

        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }

            ex.printStackTrace();
            return false;

        } finally {
            em.close();
        }
    }

    public boolean updateOne(Enrollment enrollment) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            if (isDuplicateEnrollmentForUpdate(
                    enrollment.getEnrollmentId(),
                    enrollment.getStudentId(),
                    enrollment.getCourseId())) {
                return false;
            }

            transaction.begin();

            Enrollment managedEnrollment = em.find(Enrollment.class, enrollment.getEnrollmentId());

            if (managedEnrollment == null) {
                transaction.rollback();
                return false;
            }

            Student managedStudent = em.find(Student.class, enrollment.getStudentId());
            Course managedCourse = em.find(Course.class, enrollment.getCourseId());

            managedEnrollment.setStudent(managedStudent);
            managedEnrollment.setCourse(managedCourse);
            managedEnrollment.setEnrollmentDateValue(enrollment.getEnrollmentDateValue());

            em.merge(managedEnrollment);

            transaction.commit();

            return true;

        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }

            ex.printStackTrace();
            return false;

        } finally {
            em.close();
        }
    }

    public boolean deleteOne(Enrollment enrollment) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();

            Enrollment managedEnrollment = em.find(Enrollment.class, enrollment.getEnrollmentId());

            if (managedEnrollment == null) {
                transaction.rollback();
                return false;
            }

            em.remove(managedEnrollment);

            transaction.commit();

            return true;

        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }

            ex.printStackTrace();
            return false;

        } finally {
            em.close();
        }
    }
}
