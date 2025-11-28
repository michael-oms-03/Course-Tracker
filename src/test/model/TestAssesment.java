package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class TestAssesment {
    private Assesment testAssesment1;
    private DateTimeFormatter formatter;
    private LocalDateTime testAssesment1Date;
    private LocalDateTime testDate;

    @BeforeEach
    void runBefore() {
        testAssesment1 = new Assesment("MT1", 9, "2025-10-02 18:00:00");
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        testAssesment1Date = LocalDateTime.parse("2025-10-02 18:00:00", formatter);
        testDate = LocalDateTime.parse("2025-10-24 14:30:21", formatter);
    }

    @Test
    void testAssesment() {
        assertEquals("MT1", testAssesment1.getTitle());
        assertEquals(9, testAssesment1.getCourseWeight());
        assertFalse(testAssesment1.getCompleted());
        ArrayList<String> emptyList = new ArrayList<>();
        assertEquals(emptyList, testAssesment1.getStudyTechniquesList());
        assertEquals(0, testAssesment1.getGrade());
        assertEquals(testAssesment1Date, testAssesment1.getAssesmentTime());
    }

    @Test
    void testAddStudyTechnique() {
        testAssesment1.addStudyTechnique("flash cards");
        ArrayList<String> testList = new ArrayList<>();
        testList.add("flash cards");
        assertEquals(testList, testAssesment1.getStudyTechniquesList());
        testAssesment1.addStudyTechnique("flash cards");
        assertEquals(testList, testAssesment1.getStudyTechniquesList());
        testAssesment1.addStudyTechnique("active recall");
        testList.add("active recall");

    }

    @Test
    void testRemoveAssesment() {
        testAssesment1.addStudyTechnique("flash cards");
        ArrayList<String> testList = new ArrayList<>();
        testList.add("flash cards");
        testAssesment1.addStudyTechnique("studied slides");
        testList.add("studied slides");
        assertEquals(2, testAssesment1.getStudyTechniquesList().size());
        assertEquals(testList.get(0), testAssesment1.getStudyTechniquesList().get(0));
        assertEquals(testList.get(1), testAssesment1.getStudyTechniquesList().get(1));
        testAssesment1.removeStudyTechnique(0);
        testList.remove(0);
        assertEquals(1, testAssesment1.getStudyTechniquesList().size());
        assertEquals("studied slides", testAssesment1.getStudyTechniquesList().get(0));
        testAssesment1.removeStudyTechnique(0);
        assertEquals(0, testAssesment1.getStudyTechniquesList().size());
        try {
            testAssesment1.removeStudyTechnique(0);
            fail("should have thrown exception");
        } catch (Exception e) {
            assertEquals(0, testAssesment1.getStudyTechniquesList().size());
            // pass
        }
    }

    @Test
    void testSetGrade() {
        testAssesment1.setGrade(75, true);
        assertEquals(75, testAssesment1.getGrade());
        testAssesment1.setGrade(43, true);
        assertEquals(43, testAssesment1.getGrade());
    }

    @Test
    void testSetCompleted() {
        testAssesment1.setCompleted();
        assertTrue(testAssesment1.getCompleted());
        testAssesment1.setCompleted();
        assertTrue(testAssesment1.getCompleted());
    }

    @Test
    void testSetNewAssesmentTime() {
        testAssesment1.setNewAssesmentTime("2025-10-24 14:30:21");
        assertEquals(testDate, testAssesment1.getAssesmentTime());
    }

    @Test
    void testSetNewTitle() {
        testAssesment1.setNewTitle("Term Paper");
        assertEquals("Term Paper", testAssesment1.getTitle());
    }

    @Test
    void testSetNewCourseWeight() {
        testAssesment1.setNewCourseWeight(50);
        assertEquals(50, testAssesment1.getCourseWeight());
    }

    @Test
    void testSetCompletedOrNot() {
        testAssesment1.setCompletedOrNot(true, true);
        assertTrue(testAssesment1.getCompleted());
        testAssesment1.setCompletedOrNot(false, true);
        assertFalse(testAssesment1.getCompleted());
    }
}
