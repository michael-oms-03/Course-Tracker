package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

import model.UniversitySessions;
import model.AcademicSession;
import model.Course;
import model.EventLog;
import model.Event;
import model.Assesment;

// The methods in this class were implemented using JsonSerializationDemo as a template

// Represents a reader that reads UniversitySessions from JSON data stored in file
public class JsonReaderCt {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReaderCt(String source) {
        this.source = source;
    }

    // EFFECTS: reads UniversitySessions from file and returns it;
    // throws IOException if an error occurs reading data from file
    public UniversitySessions read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        EventLog.getInstance().logEvent(new Event("Most Recent Course Tracker Data Loaded from courseTracker.json"));
        return parseUniversitySessions(jsonObject);
        
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses UniversitySessions from JSON object and returns it
    private UniversitySessions parseUniversitySessions(JSONObject jsonObject) {
        UniversitySessions uniSession = new UniversitySessions();
        addAcademicSessions(uniSession, jsonObject);
        return uniSession;
    }

    // MODIFIES: uniSession
    // EFFECTS: parses AcademicSessionsList from JSON object and adds them to uniSession
    private void addAcademicSessions(UniversitySessions uniSession, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("academicSessionList");
        for (Object json : jsonArray) {
            JSONObject nextAcademicSession = (JSONObject) json;
            addAcademicSession(uniSession, nextAcademicSession);
        }
    }

    // MODIFIES: uniSession 
    // EFFECTS: parses AcademicSession from JSON object and adds it to uniSession
    private void addAcademicSession(UniversitySessions uniSession, JSONObject jsonObject) {
        String session = jsonObject.getString("session");
        int year = jsonObject.getInt("year");
        int term = jsonObject.getInt("term");
        AcademicSession academicSession = new AcademicSession(session, year, term);
        addCourses(academicSession, jsonObject);
        uniSession.addAcademicSessionPersistence(academicSession);
    }

    // MODIFIES: academicSession
    // EFFECTS: parses courses from JSON object and adds them to academicSession
    private void addCourses(AcademicSession academicSession, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("courses");
        for (Object json : jsonArray) {
            JSONObject nextCourse = (JSONObject) json;
            addCourse(academicSession, nextCourse);
        }
    }

    // MODIFIES: academicSession 
    // EFFECTS: parses course from JSON object and adds it to academicSession
    private void addCourse(AcademicSession academicSession, JSONObject jsonObject) {
        String courseCode = jsonObject.getString("courseCode");
        int credits = jsonObject.getInt("credits");
        int goalGrade = jsonObject.getInt("goalGrade");
        Course course = new Course(courseCode, credits, goalGrade);
        int finalGrade = jsonObject.getInt("finalGrade");
        course.setFinalGrade(finalGrade, false); // issue with log
        boolean completed = jsonObject.getBoolean("completed");
        course.setCompletedOrNot(completed, false); // issue
        addAssesments(course, jsonObject);
        academicSession.addCoursePersistence(course);
    }

    // MODIFIES: course
    // EFFECTS: parses courseAssesments from JSON object and adds them to course
    private void addAssesments(Course course, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("courseAssesments");
        for (Object json : jsonArray) {
            JSONObject nextAssesment = (JSONObject) json;
            addAssesment(course, nextAssesment);
        }
    }

    // MODIFIES: course 
    // EFFECTS: parses assesment from JSON object and adds it to course
    private void addAssesment(Course course, JSONObject jsonObject) {
        String title = jsonObject.getString("title");
        int courseWeight = jsonObject.getInt("courseWeight");
        String assesmentTime = jsonObject.getString("assesmentTime");
        Assesment assesment = new Assesment(title, courseWeight, assesmentTime);
        int grade = jsonObject.getInt("grade");
        assesment.setGrade(grade, false); // issue
        boolean completed = jsonObject.getBoolean("completed");
        assesment.setCompletedOrNot(completed, false); // issue 
        addStudyTechniques(assesment, jsonObject);
        course.addAssesmentPersistence(assesment);
    }

    // MODIFIES: assesment
    // EFFECTS: parses studyTechniquesList from JSON object and adds them to assesment
    private void addStudyTechniques(Assesment assesment, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("studyTechniquesList");
        for (int index = 0; index < jsonArray.length(); index++) {
            assesment.addStudyTechniquePersistence(jsonArray.getString(index));
        }
    }

}


