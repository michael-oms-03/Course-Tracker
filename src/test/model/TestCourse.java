package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    void TestAddNewAssesment() {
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
    void TestAddKeyTakeAway() {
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
    void TestRemoveAssesment() {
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
    void TestRemoveKeyTakeAway() {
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
    void TestSetFinalGrade() {
        testCourse1.setFinalGrade(56);
        assertEquals(56, testCourse1.getFinalGrade());
        testCourse1.setFinalGrade(99);
        assertEquals(99, testCourse1.getFinalGrade());
    }

    @Test
    void TestSetNewGoalGrade() {
        testCourse1.setNewGoalGrade(85);
        assertEquals(85, testCourse1.getGoalGrade());
        testCourse1.setNewGoalGrade(93);
        assertEquals(93, testCourse1.getGoalGrade());
    }

    @Test
    void TestSetCompleted() {
        testCourse1.setCompleted();
        assertTrue(testCourse1.getCompleted());
        testCourse1.setCompleted();
        assertTrue(testCourse1.getCompleted());
    }

    @Test
    void TestSetNewCourseCode() {
       testCourse1.setNewCourseCode("CS_210");
       assertEquals("CS_210", testCourse1.getCourseCode());
       testCourse1.setNewCourseCode("210");
       testCourse1.setNewCourseCode("210");
       assertEquals("210", testCourse1.getCourseCode());
    }

}
