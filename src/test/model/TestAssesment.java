package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class TestAssesment {
    private Assesment testAssesment1;
    private DateTimeFormatter formatter; 
    private LocalDateTime TestAssesment1Date; 
    private LocalDateTime TestDate; 


    @BeforeEach
    void runBefore() {
        testAssesment1 = new Assesment("MT1", 9, "2025-10-02 18:00:00");
        formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        TestAssesment1Date = LocalDateTime.parse("2025-10-02 18:00:00", formatter);
        TestDate = LocalDateTime.parse("2025-10-24 14:30:21", formatter);
    }

    @Test
    void testAssesment() {
        assertEquals("MT1", testAssesment1.getTitle());
        assertEquals(9, testAssesment1.getCourseWeight());
        assertFalse(testAssesment1.getCompleted());
        ArrayList<String> emptyList = new ArrayList<>();
        assertEquals(emptyList, testAssesment1.getStudyTechniquesList());
        assertEquals(0, testAssesment1.getGrade());
        assertEquals(TestAssesment1Date, testAssesment1.getAssesmentTime());
    }

    @Test
    void TestAddStudyTechnique() {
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
    void TestSetGrade() {
        testAssesment1.setGrade(75);
        assertEquals(75, testAssesment1.getGrade());
        testAssesment1.setGrade(43);
        assertEquals(43, testAssesment1.getGrade());
    }

    @Test
    void TestSetCompleted() {
        testAssesment1.setCompleted();
        assertTrue(testAssesment1.getCompleted());
        testAssesment1.setCompleted();
        assertTrue(testAssesment1.getCompleted());
    }

    @Test
    void TestSetNewAssesmentTime() {
        testAssesment1.setNewAssesmentTime("2025-10-24 14:30:21");
        assertEquals(TestDate, testAssesment1.getAssesmentTime());
    }

    @Test
    void TestSetNewTitle() {
        testAssesment1.setNewTitle("Term Paper");
        assertEquals("Term Paper", testAssesment1.getTitle());
    }

    @Test
    void TestSetNewCourseWeight() {
        testAssesment1.setNewCourseWeight(50);
        assertEquals(50, testAssesment1.getCourseWeight());
    }
}
