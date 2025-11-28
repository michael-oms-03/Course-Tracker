package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestCourse {
    private Course testCourse1;

    @BeforeEach
    void runBefore() {
        testCourse1 = new Course("CPSC_210", 4, 90);
    }

    @Test
    void testCourse() {
        assertEquals("CPSC_210", testCourse1.getCourseCode());
        assertEquals(4, testCourse1.getCredits());
        assertFalse(testCourse1.getCompleted());
        assertEquals(90, testCourse1.getGoalGrade());
        assertEquals(0, testCourse1.getFinalGrade());
        ArrayList<String> emptyList = new ArrayList<>();
        assertEquals(emptyList, testCourse1.getCourseAssesments());
        assertEquals(emptyList, testCourse1.getKeyTakeAways());
    }

    @Test
    void testAddNewAssesment() {
        testCourse1.addNewAssesment("Term Paper", 15, "2025-10-30 17:30:21");
        ArrayList<Assesment> testList = new ArrayList<>();
        Assesment testAssesment1 = new Assesment("Term Paper", 15, "2025-10-30 17:30:21");
        testList.add(testAssesment1);
        assertEquals(testList.get(0).getTitle(), testCourse1.getCourseAssesments().get(0).getTitle());
        testCourse1.addNewAssesment("Term Paper", 15, "2025-10-30 17:30:21");
        assertEquals(testList.get(0).getTitle(), testCourse1.getCourseAssesments().get(0).getTitle());
        testCourse1.addNewAssesment("Final", 40, "2025-12-18 18:00:00");
        Assesment testAssesment2 = new Assesment("Final", 40, "2025-12-18 18:00:00");
        testList.add(testAssesment2);
        assertEquals(testList.get(0).getTitle(), testCourse1.getCourseAssesments().get(0).getTitle());
        assertEquals(testList.get(1).getTitle(), testCourse1.getCourseAssesments().get(1).getTitle());

    }

    @Test
    void testAddKeyTakeAway() {
        testCourse1.addKeyTakeAway("Learned how to study better");
        ArrayList<String> testList = new ArrayList<>();
        String testKeyTakeAway1 = "Learned how to study better";
        testList.add(testKeyTakeAway1);
        assertEquals(testList, testCourse1.getKeyTakeAways());
        testCourse1.addKeyTakeAway("Learned how to study better");
        assertEquals(testList, testCourse1.getKeyTakeAways());
        testCourse1.addKeyTakeAway("Figured out Abstraction finally");
        String testKeyTakeAway2 = "Figured out Abstraction finally";
        testList.add(testKeyTakeAway2);
        assertEquals(testList, testCourse1.getKeyTakeAways());

    }

    @Test
    void testRemoveAssesment() {
        testCourse1.removeAssesment("dog");
        ArrayList<Assesment> testList = new ArrayList<>();
        assertEquals(testList, testCourse1.getCourseAssesments());
        testCourse1.addNewAssesment("Term Paper", 15, "2025-10-30 17:30:21");
        Assesment testAssesment1 = new Assesment("Term Paper", 15, "2025-10-30 17:30:21");
        testList.add(testAssesment1);
        assertEquals(testList.get(0).getTitle(), testCourse1.getCourseAssesments().get(0).getTitle());
        testCourse1.removeAssesment("cat");
        assertEquals(testList.get(0).getTitle(), testCourse1.getCourseAssesments().get(0).getTitle());
        testCourse1.removeAssesment("Term Paper");
        testList.remove(testAssesment1);
        assertEquals(testList, testCourse1.getCourseAssesments());

    }

    @Test
    void testRemoveKeyTakeAway() {
        testCourse1.removeKeyTakeAway("dog");
        ArrayList<String> testList = new ArrayList<>();
        assertEquals(testList, testCourse1.getKeyTakeAways());
        testCourse1.addKeyTakeAway("Learned Java");
        String testKeyTakeAway1 = "Learned Java";
        testList.add(testKeyTakeAway1);
        assertEquals(testList, testCourse1.getKeyTakeAways());
        testCourse1.removeKeyTakeAway("cat");
        assertEquals(testList, testCourse1.getKeyTakeAways());
        testCourse1.removeKeyTakeAway("Learned Java");
        testList.remove(testKeyTakeAway1);
        assertEquals(testList, testCourse1.getKeyTakeAways());

    }

    @Test
    void testUpdateCourseDueDates() {
        testCourse1.addNewAssesment("MT1", 20, "2025-10-12 14:00:00");
        testCourse1.addNewAssesment("MT2", 20, "2025-10-22 15:00:00");
        testCourse1.updateCourseDueDates();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime testDate1 = LocalDateTime.parse("2025-10-12 14:00:00", formatter);
        LocalDateTime testDate2 = LocalDateTime.parse("2025-10-22 15:00:00", formatter);
        ArrayList<LocalDateTime> testDateList = new ArrayList<>();
        testDateList.add(testDate1);
        testDateList.add(testDate2);
        assertEquals(testDateList.get(0), testCourse1.getCourseDueDates().get(0));
        assertEquals(testDateList.get(1), testCourse1.getCourseDueDates().get(1));
        testCourse1.addNewAssesment("MT3", 20, "2025-10-28 16:00:00");
        testCourse1.updateCourseDueDates();
        LocalDateTime testDate3 = LocalDateTime.parse("2025-10-28 16:00:00", formatter);
        testDateList.add(testDate3);
        assertEquals(testDateList.get(0), testCourse1.getCourseDueDates().get(0));
        assertEquals(testDateList.get(1), testCourse1.getCourseDueDates().get(1));
        assertEquals(testDateList.get(2), testCourse1.getCourseDueDates().get(2));

    }

    @Test
    void testGetSingularAssesment() {
        testCourse1.addNewAssesment("MT1", 15, "2025-10-12 12:00:00");
        testCourse1.addNewAssesment("MT2", 20, "2025-10-14 14:00:00");
        testCourse1.addNewAssesment("MT3", 25, "2025-10-16 16:00:00");
        Assesment testAssesment1 = new Assesment("MT1", 15, "2025-10-12 12:00:00");
        Assesment testAssesment2 = new Assesment("MT2", 20, "2025-10-14 14:00:00");
        Assesment testAssesment3 = new Assesment("MT3", 25, "2025-10-16 16:00:00");
        assertEquals(testAssesment1.getTitle(), testCourse1.getSingularAssesment(0).getTitle());
        assertEquals(testAssesment2.getTitle(), testCourse1.getSingularAssesment(1).getTitle());
        testCourse1.removeAssesment("MT1");
        assertEquals(testAssesment2.getTitle(), testCourse1.getSingularAssesment(0).getTitle());
        assertEquals(testAssesment3.getTitle(), testCourse1.getSingularAssesment(1).getTitle());

    }

    @Test
    void testSetFinalGrade() {
        testCourse1.setFinalGrade(56, true);
        assertEquals(56, testCourse1.getFinalGrade());
        testCourse1.setFinalGrade(99, true);
        assertEquals(99, testCourse1.getFinalGrade());
    }

    @Test
    void testSetNewGoalGrade() {
        testCourse1.setNewGoalGrade(85);
        assertEquals(85, testCourse1.getGoalGrade());
        testCourse1.setNewGoalGrade(93);
        assertEquals(93, testCourse1.getGoalGrade());
    }

    @Test
    void testSetCompleted() {
        testCourse1.setCompleted();
        assertTrue(testCourse1.getCompleted());
        testCourse1.setCompleted();
        assertTrue(testCourse1.getCompleted());
    }

    @Test
    void testSetNewCourseCode() {
        testCourse1.setNewCourseCode("CS_210");
        assertEquals("CS_210", testCourse1.getCourseCode());
        testCourse1.setNewCourseCode("210");
        testCourse1.setNewCourseCode("210");
        assertEquals("210", testCourse1.getCourseCode());
    }

    @Test
    void testSetNewCredits() {
        testCourse1.setNewCredits(5);
        assertEquals(5, testCourse1.getCredits());
        testCourse1.setNewCredits(1);
        assertEquals(1, testCourse1.getCredits());
    }

    @Test
    void testSetCompletedOrNot() {
        testCourse1.setCompletedOrNot(true, true);
        assertTrue(testCourse1.getCompleted());
        testCourse1.setCompletedOrNot(false, true);
        assertFalse(testCourse1.getCompleted());
    }
}
