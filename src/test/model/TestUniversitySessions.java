package model;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class TestUniversitySessions {
    private UniversitySessions testUniversitySessions1;

    @BeforeEach
    void runBefore() {
        testUniversitySessions1 = new UniversitySessions();
    }

    @Test
    void testUniversitySessions() {
        ArrayList<AcademicSession> emptyList = new ArrayList<>(); 
        assertEquals(emptyList, testUniversitySessions1.getAcademicSessionsList());


    }

    @Test
    void testAddAcademicSession() {
        ArrayList<AcademicSession> emptyList = new ArrayList<>(); 
        assertEquals(emptyList, testUniversitySessions1.getAcademicSessionsList());
        testUniversitySessions1.addAcademicSession("2025W1", 2025, 1);
        AcademicSession testAcademicSession = new AcademicSession("2025W1", 2025, 1);
        emptyList.add(testAcademicSession);
        assertEquals(emptyList.get(0).getSession(), testUniversitySessions1.getAcademicSessionsList().get(0).getSession());
        testUniversitySessions1.addAcademicSession("2024W1", 2024, 1);
        AcademicSession testAcademicSession2 = new AcademicSession("2024W1", 2024, 1);
        emptyList.add(testAcademicSession2);
        assertEquals(emptyList.get(0).getSession(), testUniversitySessions1.getAcademicSessionsList().get(0).getSession());
        assertEquals(emptyList.get(1).getSession(), testUniversitySessions1.getAcademicSessionsList().get(1).getSession());
        testUniversitySessions1.addAcademicSession("2024W1", 2024, 1);
        assertEquals(emptyList.get(0).getSession(), testUniversitySessions1.getAcademicSessionsList().get(0).getSession());
        assertEquals(emptyList.get(1).getSession(), testUniversitySessions1.getAcademicSessionsList().get(1).getSession());
        assertEquals(emptyList.size(), testUniversitySessions1.getAcademicSessionsList().size());
    
    }


}
