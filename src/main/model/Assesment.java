package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents a academic assesment such as an assignment or exam that has a title, grade, courseWeight(percentage),
// a date and time for the assesment with assesmentTime, a completed status, 
// and a list of String for studyTechniquesList 
public class Assesment implements Writable {
    private String title;
    private int grade;
    private int courseWeight;
    private LocalDateTime assesmentTime;
    private boolean completed;
    private ArrayList<String> studyTechniquesList;
    private DateTimeFormatter formatter; // POSSIBLE READING WRITING ISSUE
    // Learned how to use a DateTimeFormatter from source:
    // https://www.baeldung.com/java-datetimeformatter

    // REQUIRES: 0 < courseWeight <= 100, assesment is a string of a date with a
    // time of pattern "yyyy-MM-dd HH:mm:ss"
    // EFFECTS: Constructs an Assesment with a given title, courseWeight, and
    // assesmentTime.
    // sets grade to 0, completed to false, and creates an empty list of String for
    // studyTechniquesList.
    public Assesment(String title, int courseWeight, String assesmentTime) {
        this.formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.assesmentTime = LocalDateTime.parse(assesmentTime, formatter);
        // Learned how to use a DateTimeFormatter from source:
        // https://www.baeldung.com/java-datetimeformatter
        this.title = title;
        this.courseWeight = courseWeight;
        this.grade = 0;
        this.completed = false;
        this.studyTechniquesList = new ArrayList<String>();

    }

    // MODIFIES: this
    // EFFECTS: checks studyTechniquesList to see if the given StudyTechnique is
    // already contained in the list
    // if the studytechnique is already in the list do nothing otherwise add the
    // studyTechnique to the list
    public boolean addStudyTechnique(String studyTechnique) {
        if (!studyTechniquesList.contains(studyTechnique)) {
            studyTechniquesList.add(studyTechnique);
            EventLog.getInstance().logEvent(new Event("Successfully Added Study Technique: " + studyTechnique));
            return true;
        } else {
            EventLog.getInstance().logEvent(new Event("Failed to add Duplicate Study Technique: " + studyTechnique));
            return false;
        }

    }

    // MODIFIES: this
    // EFFECTS: adds studyTechnique to studyTechniquesList.
    // For usage in persistence package only!
    public void addStudyTechniquePersistence(String studyTechnique) {
        studyTechniquesList.add(studyTechnique);
    }

    public void setNewTitle(String title) {
        EventLog.getInstance().logEvent(new Event("Edited Assesment Title from " + this.title + " to " + title));
        this.title = title;
    }

    public void setGrade(int grade, boolean eventLog) {
        this.grade = grade;
        if (eventLog) {
            EventLog.getInstance().logEvent(new Event("Edited Grade of " + title + " to: " + grade));
        }
    }

    public void setCompleted() {
        this.completed = true;
        EventLog.getInstance().logEvent(new Event(title + "'s Completion Status Set to: " + this.completed));
    }

    public void setCompletedOrNot(boolean completed, boolean eventLog) {
        this.completed = completed;
        if (eventLog) {
            EventLog.getInstance().logEvent(new Event(title + "'s Completion Status Set to: " + this.completed));
        }
    }

    public void setNewAssesmentTime(String assesmentTime) {
        this.assesmentTime = LocalDateTime.parse(assesmentTime, formatter);
        EventLog.getInstance().logEvent(new Event("Edited Assesment Time of " + title + " to: " + this.assesmentTime));
    }

    public void setNewCourseWeight(int courseWeight) {
        this.courseWeight = courseWeight;
        EventLog.getInstance().logEvent(new Event("Edited Assesment Weight of " + title + " to: " + courseWeight));
    }

    public ArrayList<String> getStudyTechniquesList() {
        return this.studyTechniquesList;
    }

    public int getGrade() {
        return this.grade;
    }

    public boolean getCompleted() {
        return this.completed;
    }

    public LocalDateTime getAssesmentTime() {
        return this.assesmentTime;
    }

    public int getCourseWeight() {
        return this.courseWeight;
    }

    public String getTitle() {
        return this.title;
    }

    // REQUIRES: indexOfStudyTechnique >= 0
    // MODIFIES: this
    // EFFECTS: removes studyTechnique from studyTechniquesList based on provided
    // index, if index is out of range throws unchecked nullPointerException
    public void removeStudyTechnique(int indexOfStudyTechnique) {
        String studyTechnique = this.studyTechniquesList.get(indexOfStudyTechnique);
        this.studyTechniquesList.remove(indexOfStudyTechnique);
        EventLog.getInstance().logEvent(new Event("Successfully Removed Study Technique: " + studyTechnique));
    }

    // The methods toJson and academicSessionsToJson were implemented using
    // JsonSerializationDemo as a template

    // MODIFES: JSON_STORE
    // EFFECTS: returns Assesment as a JSONObject
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("title", title);
        json.put("courseWeight", courseWeight);
        json.put("grade", grade);
        json.put("completed", completed);
        json.put("assesmentTime", getAssesmentTime().format(formatter));
        json.put("studyTechniquesList", studyTechniquesToJson());
        return json;
    }

    // MODIFIES: JSON_STORE
    // EFFECTS: returns studyTechniques in this assesment as a JSON array
    private JSONArray studyTechniquesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (String studyTechnique : studyTechniquesList) {
            jsonArray.put(studyTechnique);
        }

        return jsonArray;
    }
    
}
