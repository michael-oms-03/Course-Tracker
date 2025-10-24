package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.stream.Stream;
import java.util.ArrayList;

import org.json.*;

import model.UniversitySessions;
import model.AcademicSession;
import model.Course;
import model.Assesment;

// Represents a reader that reads UniversitySessions from JSON data stored in file
public class JSONReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JSONReader(String source) {
        //stub
    }

    // EFFECTS: reads UniversitySessions from file and returns it;
    // throws IOException if an error occurs reading data from file
    public UniversitySessions read() throws IOException {
        //stub
        UniversitySessions uniSession = new UniversitySessions();
        return uniSession;
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        //stub
        return "string";
    }

    // EFFECTS: parses UniversitySessions from JSON object and returns it
    private UniversitySessions parseUniversitySessions(JSONObject jsonObject) {
        //stub
        UniversitySessions uniSession = new UniversitySessions();
        return uniSession;
    }

    // MODIFIES: uniSession
    // EFFECTS: parses AcademicSessionsList from JSON object and adds them to uniSession
    private void addAcademicSessions(UniversitySessions uniSession, JSONObject jsonObject) {
        //stub 
    }

    // MODIFIES: uniSession 
    // EFFECTS: parses AcademicSession from JSON object and adds it to uniSession
    private void addAcademicSession(UniversitySessions uniSession, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: academicSession
    // EFFECTS: parses courses from JSON object and adds them to academicSession
    private void addCourses(AcademicSession academicSession, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: academicSession 
    // EFFECTS: parses course from JSON object and adds it to academicSession
    private void addCourse(AcademicSession academicSession, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: course
    // EFFECTS: parses courseAssesments from JSON object and adds them to course
    private void addAssesments(Course course, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: course 
    // EFFECTS: parses assesment from JSON object and adds it to course
    private void addAssesment(Course course, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: assesment
    // EFFECTS: parses studyTechniquesList from JSON object and adds them to assesment
    private void addStudyTechniques(Assesment assesment, JSONObject jsonObject) {
        //stub
    }

}


