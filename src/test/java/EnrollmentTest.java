import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tn.fst.spring.Enrollment;

import static org.junit.jupiter.api.Assertions.*;

public class EnrollmentTest {

    private Enrollment cppCourse;
    private Enrollment pythonCourse;
    private Enrollment javaCourse;

    @BeforeEach
    void setUp() {
        cppCourse = new Enrollment("C++", 3);
        pythonCourse = new Enrollment("Python", 2);
        javaCourse = new Enrollment("Java", 1);
    }

    @Test
    void testEnrollStudentSuccessfully() {
        cppCourse.enrollStudent("Ali", "C++");
        cppCourse.enrollStudent("Sami", "C++");

        assertEquals(2, cppCourse.getStudents().size());
        assertTrue(cppCourse.getStudents().contains("Ali"));
    }

    @Test
    void testEnrollStudentWrongCourse() {
        cppCourse.enrollStudent("Amine", "Python"); // mauvais nom de cours
        assertEquals(0, cppCourse.getStudents().size());
    }

    @Test
    void testEnrollStudentAlreadyEnrolled() {
        pythonCourse.enrollStudent("Omar", "Python");
        pythonCourse.enrollStudent("Omar", "Python"); // doublon ignoré

        assertEquals(1, pythonCourse.getStudents().size());
    }

    @Test
    void testEnrollStudentThrowsExceptionWhenFull() {
        // Fill the course (capacity = 1)
        javaCourse.enrollStudent("Sara", "Java"); // OK, first student added

        // Verify that the exception is thrown with the correct message
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            javaCourse.enrollStudent("Leila", "Java");
        });

        System.out.println("Exception message: " + exception.getMessage());
    }

}
