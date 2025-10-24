package persistence;

import model.UniversitySessions;
import model.AcademicSession;
import model.Course;
import model.Assesment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class TestJSON {
    protected void checkUniversitySessions(ArrayList<AcademicSession> asList, UniversitySessions uniSessions) {
        assertEquals(asList.size(), uniSessions.getAcademicSessionsList().size());
    }

    protected void checkAcademicSessionSingle(String s, int y, int t, double sa, int sc, AcademicSession as) {
        assertEquals(s, as.getSession());
        assertEquals(y, as.getYear());
        assertEquals(t, as.getTerm());
        assertEquals(sa, as.getSessionAverage());
        assertEquals(sc, as.getSessionCredits());
    }

    protected void checkAcademicSessionList(ArrayList<Course> cs, ArrayList<LocalDateTime> sdd, AcademicSession as) {
        assertEquals(cs.size(), as.getCourses().size());
        assertEquals(sdd.size(), as.getSessionDueDates().size());
    }

    protected void checkCourseSingle(String cc, int c, int fg, int gg, boolean ct, Course course) {
        assertEquals(cc, course.getCourseCode());
        assertEquals(c, course.getCredits());
        assertEquals(fg, course.getFinalGrade());
        assertEquals(gg, course.getGoalGrade());
        assertEquals(ct, course.getCompleted());
    }

    protected void checkCourseList(ArrayList<Assesment> ca, ArrayList<LocalDateTime> cdd, Course course) {
        assertEquals(ca.size(), course.getCourseAssesments().size());
        assertEquals(cdd.size(), course.getCourseDueDates().size());
    }

    protected void checkAssesmentSingle(String t, int g, int cw, LocalDateTime at, boolean ct, Assesment a) {
        assertEquals(t, a.getTitle());
        assertEquals(g, a.getGrade());
        assertEquals(cw, a.getCourseWeight());
        assertEquals(at, a.getAssesmentTime());
        assertEquals(ct, a.getCompleted());
    }

    protected void checkAssesmentList(ArrayList<String> studyTechniquesList, Assesment a) {
        assertEquals(studyTechniquesList.size(), a.getStudyTechniquesList().size());
        int index = 0;
        for (String studyTechnique : studyTechniquesList) {
            assertEquals(studyTechnique, a.getStudyTechniquesList().get(index));
            index++;
        }
    }
}
