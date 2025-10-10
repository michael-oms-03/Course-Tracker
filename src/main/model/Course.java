package model;

import java.time.LocalDateTime;
import java.util.ArrayList;

// Represents a course having a courseCode, credits, finalGrade, goalGrade, a completed status,
// a list of Assesments called courseAssesments, and a list of Strings called keyTakeAways
public class Course {
    private String courseCode;
    private int credits;
    private int finalGrade;
    private int goalGrade;
    private boolean completed;
    private ArrayList<Assesment> courseAssesments;
    private ArrayList<String> keyTakeAways;
    
    // REQUIRES: credits > 0, 0 < goalGrade <= 100
    // EFFECTS: Constructs a course with a given courseCode, credits, and goalGrade.
    // sets finalGrade to 0, sets completed to false, creates an empty list of Assesments for courseAssesments, 
    // creates an empty list of Strings for keyTakeAways
    public Course(String courseCode, int credits, int goalGrade) {
        // stub
    }

    // REQUIRES: 0 < courseWeight <= 100, assesment is a date with a time
    // MODIFIES: this
    // EFFECTS: checks if the assesment is contained in courseAssesments using title and if it is do nothing,
    // otherwise adds the assesment to courseAssesments
    public void addNewAssesment(String title, int courseWeight, String assesmentTime) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: checks if the takeAway is contained in keyTakeAways and if it is do nothing,
    // otherwise adds the takeAway to keyTakeAways
    public void addKeyTakeAway(String takeAway) {
        //stub 
    }

    // MODIFIES: this
    // EFFECTS: checks if the assesment is contained in courseAssesments using title and if it is 
    // remove it from courseAssesments, otherwise do nothing
    public void removeAssesment(String title) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: checks if the takeAway is contained in keyTakeAways and if it is remove it from keyTakeAways,
    // otherwise do nothing
    public void removeKeyTakeAway(String takeAway) {
        //stub 
    }

    public void setNewGoalGrade(int goalGrade) {
        //stub
    }

    public void setNewCourseCode(String courseCode) {
        //stub
    }

    public void setFinalGrade(int finalGrade) {
        //stub
    }

    public void setCompleted() {
        //stub
    }

    public int getGoalGrade() {
        //stub
        return 1;
    }

    public int getFinalGrade() {
        //stub
        return 1;
    }

    public boolean getCompleted() {
        //stub
        return false;
    }

    public String getCourseCode() {
        //stub
        return "courseCode";
    }

    public int getCredits() {
        //stub
        return 1;
    }

    public ArrayList<Assesment> getCourseAssesments() {
        //stub
        return courseAssesments;
    }

    public ArrayList<String> getKeyTakeAways() {
        //stub
        return keyTakeAways;
    }
}


