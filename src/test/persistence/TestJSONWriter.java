package persistence;

import model.Assesment;
import model.AcademicSession;
import model.UniversitySessions;
import model.Course;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
public class TestJSONWriter extends TestJSON{
    //NOTE TO CPSC 210 STUDENTS: the strategy in designing tests for the JsonWriter is to
    //write data to a file and then use the reader to read it back in and check that we
    //read in a copy of what was written out.

    @Test
    void testWriterInvalidFile() {
        try {
            JSONWriter writer = new JSONWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyUniSessions() {
        try {
            UniversitySessions uniSessions = new UniversitySessions();
            JSONWriter writer = new JSONWriter("./data/writerEmptyUniSessionsTest.json");
            writer.open();
            writer.write(uniSessions);
            writer.close();

            JSONReader reader = new JSONReader("./data/testWriterEmptyWorkroom.json");
            uniSessions = reader.read();
            assertEquals(0, uniSessions.getAcademicSessionsList().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralWorkroom() {
        try {
            UniversitySessions uniSessions = new UniversitySessions();
            uniSessions.addAcademicSession("2025W1", 2025, 1);
            uniSessions.getAcademicSessionsList().get(0).addCourse("T", 4, 90); 
            Course course = uniSessions.getAcademicSessionsList().get(0).getSingularCourse(0);
            course.addNewAssesment("MT1", 9, "2025-09-27 18:00:00");
            course.getSingularAssesment(0).addStudyTechnique("practiced with edx modules");
            JSONWriter writer = new JSONWriter("./data/writerSimpleUniSessionsTest.json");
            writer.open();
            writer.write(uniSessions);
            writer.close();
            JSONReader reader = new JSONReader("./data/writerSimpleUniSessionsTest.json");
            uniSessions = reader.read();
            assertEquals(1, uniSessions.getAcademicSessionsList().size());
            checkAcademicSessionSingle("2025w1", 2025, 1, 0, 4, uniSessions.getAcademicSessionsList().get(0));
            assertEquals(1, uniSessions.getAcademicSessionsList().get(0).getCourses().size());
            checkCourseSingle("T", 4, 0, 90, false, uniSessions.getAcademicSessionsList().get(0).getSingularCourse(0));
            Assesment a = uniSessions.getAcademicSessionsList().get(0).getSingularCourse(0).getSingularAssesment(0);
            checkAssesmentSingle("MT1", 0, 9, a.getAssesmentTime(), false, a);
            assertEquals("practiced with edx modules", a.getStudyTechniquesList().get(0));
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}

