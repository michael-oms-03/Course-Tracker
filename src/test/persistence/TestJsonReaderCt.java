package persistence;

import org.junit.jupiter.api.Test;

import model.UniversitySessions;
import model.AcademicSession;
import model.Course;
import model.Assesment;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

// The tests in this class were implemented using JsonSerializationDemo as a template
public class TestJsonReaderCt extends TestJsonCt {

    @Test
    void testReaderNonExistentFile() {
        JsonReaderCt reader = new JsonReaderCt("./data/noSuchFile.json");
        try {
            UniversitySessions universitySessions = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyUniversitySession() {
        JsonReaderCt reader = new JsonReaderCt("./data/emptyUniSessionsTest.json");
        try {
            UniversitySessions universitySessions = reader.read();
            assertEquals(0, universitySessions.getAcademicSessionsList().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderSimplelUniversitySession() {
        JsonReaderCt reader = new JsonReaderCt("./data/simpleUniSessionsTest.json");
        Assesment testAssesment = new Assesment("MT2", 9, "2025-10-15 18:30:00");
        LocalDateTime testldt = testAssesment.getAssesmentTime();
        try {
            UniversitySessions universitySessions = reader.read();
            ArrayList<AcademicSession> academicSessionList = universitySessions.getAcademicSessionsList();
            assertEquals(1, academicSessionList.size());
            checkAcademicSessionSingle("2025W1", 2025, 1, 91, 7, academicSessionList.get(0));
            assertEquals(2, academicSessionList.get(0).getCourses().size());
            Course course1 = academicSessionList.get(0).getSingularCourse(0);
            Course course2 = academicSessionList.get(0).getSingularCourse(1);
            checkCourseSingle("CPSC210", 4, 91, 90, true, course1);
            checkCourseSingle("COGS200", 3, 0, 92, false, course2);
            assertEquals(1, course1.getCourseAssesments().size());
            assertEquals(0, course2.getCourseAssesments().size());
            Assesment assesment = course1.getSingularAssesment(0);
            checkAssesmentSingle("MT2", 94, 9, testldt, true, assesment);
            assertEquals(1, assesment.getStudyTechniquesList().size());
            assertEquals("Practiced with the practice midterm", assesment.getStudyTechniquesList().get(0));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}

