package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestAcademicSession {
    private AcademicSession testAcademicSession1;

    @BeforeEach
    void runBefore() {
        testAcademicSession1 = new AcademicSession("2025W1", 2025, 1);
    }

    @Test
    void testAcademicSession() {
        assertEquals("2025W1", testAcademicSession1.getSession());
        assertEquals(2025, testAcademicSession1.getYear());
        assertEquals(1, testAcademicSession1.getTerm());
        assertEquals(0, testAcademicSession1.getSessionAverage());
        assertEquals(0, testAcademicSession1.getSessionCredits());
        ArrayList<Course> testCourseList = new ArrayList<>();
        assertEquals(testCourseList, testAcademicSession1.getCourses());
    }

    @Test 
    void testAddCourse() {
        testAcademicSession1.addCourse("CPSC_110", 4, 85);
        ArrayList<Course> testCourseList = new ArrayList<>();
        Course testCourse1 = new Course("CPSC_110", 4, 85);
        testCourseList.add(testCourse1);
        assertEquals(testCourseList, testAcademicSession1.getCourses());
        testAcademicSession1.addCourse("CPSC_110", 4, 85);
        assertEquals(testCourseList, testAcademicSession1.getCourses());
        testAcademicSession1.addCourse("CPSC_210", 4, 85);
        Course testCourse2 = new Course("CPSC_210", 4, 85);
        testCourseList.add(testCourse2);
        assertEquals(testCourseList, testAcademicSession1.getCourses());

    }

    @Test 
    void testRemoveCourse() {
        testAcademicSession1.removeCourse("CPSC_121");
        ArrayList<Course> testCourseList = new ArrayList<>();
        assertEquals(testCourseList, testAcademicSession1.getCourses());
        testAcademicSession1.addCourse("CPSC_110", 4, 85);
        Course testCourse1 = new Course("CPSC_110", 4, 85);
        testCourseList.add(testCourse1);
        assertEquals(testCourseList, testAcademicSession1.getCourses());
        testAcademicSession1.removeCourse("CPSC_121");
        assertEquals(testCourseList, testAcademicSession1.getCourses());
        testAcademicSession1.removeCourse("CPSC_110");
        testCourseList.remove(testCourse1);
        assertEquals(testCourseList, testAcademicSession1.getCourses());
        Course testCourse2 = new Course("CPSC_210", 4, 95);
        testAcademicSession1.addCourse("CPSC_110", 4, 85);
        testAcademicSession1.addCourse("CPSC_210", 4, 95);
        testCourseList.add(testCourse1);
        testCourseList.add(testCourse2);
        assertEquals(testCourseList, testAcademicSession1.getCourses());
        testAcademicSession1.removeCourse("CPSC_210");
        testCourseList.remove(testCourse2);
        assertEquals(testCourseList, testAcademicSession1.getCourses());
        testAcademicSession1.removeCourse("CPSC_110");
        testCourseList.remove(testCourse1);
        assertEquals(testCourseList, testAcademicSession1.getCourses());

    }

    @Test
    void testUpdateSessionAverage() {
        testAcademicSession1.addCourse("CPSC_110", 4, 80);
        testAcademicSession1.addCourse("CPSC_210", 4, 73);
        testAcademicSession1.addCourse("CPSC_310", 4, 90);
        Course completedCourse1 = testAcademicSession1.getSingularCourse(0);
        completedCourse1.setCompleted();
        completedCourse1.setFinalGrade(80);
        Course completedCourse2 = testAcademicSession1.getSingularCourse(2);
        completedCourse2.setCompleted();
        completedCourse2.setFinalGrade(90);
        testAcademicSession1.updateSessionAverage();
        assertEquals(85.0, testAcademicSession1.getSessionAverage());
        Course completedCourse3 = testAcademicSession1.getSingularCourse(1);
        completedCourse3.setCompleted();
        completedCourse3.setFinalGrade(73);
        testAcademicSession1.updateSessionAverage();
        double maths1 = 80 + 90 + 73;
        double maths2 = maths1 % 3;
        assertEquals(maths2, testAcademicSession1.getSessionAverage());
        testAcademicSession1.removeCourse("CPSC_210");
        testAcademicSession1.updateSessionAverage();
        assertEquals(85.0, testAcademicSession1.getSessionAverage());
    }

    @Test
    void testUpdateSessionCredits() {
        testAcademicSession1.addCourse("CPSC_110", 4, 80);
        testAcademicSession1.addCourse("CPSC_210", 4, 73);
        testAcademicSession1.addCourse("CPSC_310", 4, 90);
        testAcademicSession1.updateSessionCredits();
        assertEquals(12, testAcademicSession1.getSessionCredits());
        testAcademicSession1.removeCourse("CPSC_210");
        testAcademicSession1.updateSessionCredits();
        assertEquals(8, testAcademicSession1.getSessionCredits());
        testAcademicSession1.addCourse("CPSC_121", 2, 70);
        testAcademicSession1.updateSessionCredits();
        assertEquals(10, testAcademicSession1.getSessionCredits());
        testAcademicSession1.removeCourse("CPSC_110");
        testAcademicSession1.removeCourse("CPSC_310");
        testAcademicSession1.updateSessionCredits();
        assertEquals(2, testAcademicSession1.getSessionCredits());
        testAcademicSession1.removeCourse("CPSC_121");
        testAcademicSession1.updateSessionCredits();
        assertEquals(0, testAcademicSession1.getSessionCredits());
    }

    @Test
    void testGetSingularCourse() {
        testAcademicSession1.addCourse("CPSC_110", 4, 80);
        testAcademicSession1.addCourse("CPSC_210", 4, 73);
        testAcademicSession1.addCourse("CPSC_310", 4, 90);
        Course testCourse1 = new Course("CPSC_110", 4, 80);
        Course testCourse2 = new Course("CPSC_210", 4, 73);
        Course testCourse3 = new Course("CPSC_310", 4, 90);
        assertEquals(testCourse1, testAcademicSession1.getSingularCourse(0));
        assertEquals(testCourse2, testAcademicSession1.getSingularCourse(1));
        testAcademicSession1.removeCourse("CPSC_110");
        assertEquals(testCourse3, testAcademicSession1.getSingularCourse(1));
        assertEquals(testCourse2, testAcademicSession1.getSingularCourse(0));
    }

    @Test
    void testSetNewSession() {
        testAcademicSession1.setNewSession("2024W2");
        assertEquals("2024W2", testAcademicSession1.getSession());
        testAcademicSession1.setNewSession("random Session");
        assertEquals("random Session", testAcademicSession1.getSession());
    }

    @Test
    void testSetNewYear() {
        testAcademicSession1.setNewYear(2024);
        assertEquals(2024, testAcademicSession1.getYear());
        testAcademicSession1.setNewYear(2077);
        assertEquals(2077, testAcademicSession1.getYear());
    }

    @Test
    void testSetNewTerm() {
        testAcademicSession1.setNewTerm(2);
        assertEquals(2, testAcademicSession1.getTerm());
        testAcademicSession1.setNewTerm(1);
        assertEquals(1, testAcademicSession1.getTerm());
    }

}
