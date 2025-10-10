package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
        assertEquals(testCourseList.get(0).getCourseCode(), testAcademicSession1.getCourses().get(0).getCourseCode());
        testAcademicSession1.addCourse("CPSC_110", 4, 85);
        assertEquals(testCourseList.get(0).getCourseCode(), testAcademicSession1.getCourses().get(0).getCourseCode());
        assertEquals(testCourseList.size(), testAcademicSession1.getCourses().size());
        testAcademicSession1.addCourse("CPSC_210", 4, 85);
        Course testCourse2 = new Course("CPSC_210", 4, 85);
        testCourseList.add(testCourse2);
        assertEquals(testCourseList.get(0).getCourseCode(), testAcademicSession1.getCourses().get(0).getCourseCode());
        assertEquals(testCourseList.get(1).getCourseCode(), testAcademicSession1.getCourses().get(1).getCourseCode());
        assertEquals(testCourseList.size(), testAcademicSession1.getCourses().size());

    }

    @Test 
    void testRemoveCourse() {
        testAcademicSession1.removeCourse("CPSC_121");
        ArrayList<Course> testCourseList = new ArrayList<>();
        assertEquals(testCourseList, testAcademicSession1.getCourses());
        testAcademicSession1.addCourse("CPSC_110", 4, 85);
        Course testCourse1 = new Course("CPSC_110", 4, 85);
        testCourseList.add(testCourse1);
        assertEquals(testCourseList.get(0).getCourseCode(), testAcademicSession1.getCourses().get(0).getCourseCode());
        testAcademicSession1.removeCourse("CPSC_121");
        assertEquals(testCourseList.get(0).getCourseCode(), testAcademicSession1.getCourses().get(0).getCourseCode());
        testAcademicSession1.removeCourse("CPSC_110");
        testCourseList.remove(testCourse1);
        assertEquals(testCourseList, testAcademicSession1.getCourses());
        Course testCourse2 = new Course("CPSC_210", 4, 95);
        testAcademicSession1.addCourse("CPSC_110", 4, 85);
        testAcademicSession1.addCourse("CPSC_210", 4, 95);
        testCourseList.add(testCourse1);
        testCourseList.add(testCourse2);
        assertEquals(testCourseList.get(0).getCourseCode(), testAcademicSession1.getCourses().get(0).getCourseCode());
        assertEquals(testCourseList.get(1).getCourseCode(), testAcademicSession1.getCourses().get(1).getCourseCode());
        assertEquals(testCourseList.size(), testAcademicSession1.getCourses().size());
        testAcademicSession1.removeCourse("CPSC_210");
        testCourseList.remove(testCourse2);
        assertEquals(testCourseList.get(0).getCourseCode(), testAcademicSession1.getCourses().get(0).getCourseCode());
        assertEquals(testCourseList.size(), testAcademicSession1.getCourses().size());
        testAcademicSession1.removeCourse("CPSC_110");
        testCourseList.remove(testCourse1);
        assertEquals(testCourseList, testAcademicSession1.getCourses());

    }

    @Test
    void testUpdateSessionAverage() {
        testAcademicSession1.addCourse("CPSC_110", 4, 80);
        testAcademicSession1.addCourse("CPSC_210", 4, 73);
        testAcademicSession1.addCourse("CPSC_310", 4, 90);
        testAcademicSession1.getSingularCourse(0).setCompleted();
        testAcademicSession1.getSingularCourse(0).setFinalGrade(80);
        testAcademicSession1.getSingularCourse(2).setCompleted();
        testAcademicSession1.getSingularCourse(2).setFinalGrade(90);
        testAcademicSession1.updateSessionAverage();
        assertEquals(85.0, testAcademicSession1.getSessionAverage());
        testAcademicSession1.getSingularCourse(1).setCompleted();
        testAcademicSession1.getSingularCourse(1).setFinalGrade(73);
        testAcademicSession1.updateSessionAverage();
        double maths1 = 80 + 90 + 73;
        double maths2 = maths1 / 3;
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
        assertEquals(testCourse1.getCourseCode(), testAcademicSession1.getSingularCourse(0).getCourseCode());
        assertEquals(testCourse2.getCourseCode(), testAcademicSession1.getSingularCourse(1).getCourseCode());
        testAcademicSession1.removeCourse("CPSC_110");
        assertEquals(testCourse3.getCourseCode(), testAcademicSession1.getSingularCourse(1).getCourseCode());
        assertEquals(testCourse2.getCourseCode(), testAcademicSession1.getSingularCourse(0).getCourseCode());
    }

    @Test
    void testUpdateSessionDueDates() {
        testAcademicSession1.addCourse("CPSC_110", 4, 80);
        testAcademicSession1.addCourse("CPSC_210", 4, 73);
        testAcademicSession1.addCourse("CPSC_310", 4, 90);
        testAcademicSession1.getSingularCourse(0).addNewAssesment("MT1", 10, "2025-10-01 14:00:00");
        testAcademicSession1.updateSessionDueDates();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime testDate = LocalDateTime.parse("2025-10-01 14:00:00", formatter);
        ArrayList<LocalDateTime> testDateList = new ArrayList<>();
        testDateList.add(testDate);
        assertEquals(testDateList.get(0), testAcademicSession1.getSessionDueDates().get(0));
        testAcademicSession1.getSingularCourse(1).addNewAssesment("MT2", 10, "2025-10-15 15:00:00");
        LocalDateTime testDate2 = LocalDateTime.parse("2025-10-15 15:00:00", formatter);
        testDateList.add(testDate2);
        testAcademicSession1.updateSessionDueDates();
        assertEquals(testDateList.get(0), testAcademicSession1.getSessionDueDates().get(0));
        assertEquals(testDateList.get(1), testAcademicSession1.getSessionDueDates().get(1));
        assertEquals(testDateList.size(), testAcademicSession1.getSessionDueDates().size());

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
