package model;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

// Represents a academic assesment such as an assignment or exam that has a title, grade, courseWeight(percentage),
// a date and time for the assesment with assesmentTime, a completed status, 
// and a list of String for studyTechniquesList 
public class Assesment {
    private String title;
    private int grade;
    private int courseWeight;
    private LocalDateTime assesmentTime;
    private boolean completed;
    private ArrayList<String> studyTechniquesList;

    // REQUIRES: 0 < courseWeight <= 100, assesment is a date with a time
    // EFFECTS: Constructs an Assesment with a given title, courseWeight, and assesmentTime.
    // sets grade to 0, completed to false, and creates an empty list of String for studyTechniquesList.
    public Assesment(String title, int courseWeight, String assesmentTime) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.assesmentTime = LocalDateTime.parse(assesmentTime, formatter);
        // stub
    }

    // MODIFIES: this
    // EFFECTS: checks studyTechniquesList to see if the given StudyTechnique is already contained in the list
    // if the studytechnique is already in the list do nothing otherwise add the studyTechnique to the list 
    public void addStudyTechnique(String studyTechnique) {
        //stub 
    }

    public void setNewTitle(String title){
        //stub
    }

    public void setGrade(int grade) {
        //stub
    }

    public void setCompleted() {
        //stub
    }

    public void setNewAssesmentTime(String assesmentTime) {
        //stub
    }

    public void setNewCourseWeight(int courseWeight) {
        //stub
    }

    public ArrayList<String> getStudyTechniquesList() {
        //stub 
        return studyTechniquesList;
    }

    public int getGrade() {
        //stub
        return 1;
    }

    public boolean getCompleted() {
        //stub
        return false;
    }

    public LocalDateTime getAssesmentTime() {
        //stub
        return assesmentTime;
    }

    public int getCourseWeight() {
        //stub
        return 1;
    }

    public String getTitle() {
        //stub
        return "hi";
    }
}
