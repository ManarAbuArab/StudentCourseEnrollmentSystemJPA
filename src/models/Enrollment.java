package models;

import java.io.Serializable;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "enrollment")
public class Enrollment implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "enrollment_id")
    private int enrollmentId;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @Column(name = "enrollment_date")
    private Date enrollmentDate;

    public Enrollment() {
    }

    public Enrollment(Student student, Course course, Date enrollmentDate) {
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate;
    }

    public Enrollment(int enrollmentId, Student student, Course course, Date enrollmentDate) {
        this.enrollmentId = enrollmentId;
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Date getEnrollmentDateValue() {
        return enrollmentDate;
    }

    public void setEnrollmentDateValue(Date enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public String getEnrollmentDate() {
        if (enrollmentDate == null) {
            return null;
        }
        return enrollmentDate.toString();
    }

    public void setEnrollmentDate(String enrollmentDate) {
        if (enrollmentDate == null || enrollmentDate.isEmpty()) {
            this.enrollmentDate = null;
        } else {
            this.enrollmentDate = Date.valueOf(enrollmentDate);
        }
    }

    public int getStudentId() {
        if (student == null) {
            return 0;
        }
        return student.getStudentId();
    }

    public int getCourseId() {
        if (course == null) {
            return 0;
        }
        return course.getCourseId();
    }

    @Override
    public String toString() {
        return "enrollmentId=" + enrollmentId
                + ", studentId=" + getStudentId()
                + ", courseId=" + getCourseId()
                + ", enrollmentDate=" + getEnrollmentDate() + "\n";
    }
}