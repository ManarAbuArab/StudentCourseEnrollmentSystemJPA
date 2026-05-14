package dao;

import config.JPAUtil;
import java.util.List;
import javax.persistence.EntityManager;
import models.Course;

public class CourseDAO {

    public List<Integer> getAllCoursesIds() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT c.courseId FROM Course c ORDER BY c.courseId",
                    Integer.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public Course findById(int courseId) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.find(Course.class, courseId);
        } finally {
            em.close();
        }
    }
}