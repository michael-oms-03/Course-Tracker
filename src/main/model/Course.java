package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents a course having a courseCode, credits, finalGrade, goalGrade, a completed status,
// a list of Assesments called courseAssesments, and a list of Strings called keyTakeAways
public class Course implements Writable {
    private String courseCode;
    private int credits;
    private int finalGrade;
    private int goalGrade;
    private boolean completed;
    private ArrayList<Assesment> courseAssesments; // 0..*
    private ArrayList<String> keyTakeAways;
    private ArrayList<LocalDateTime> courseDueDates;

    // REQUIRES: credits > 0, 0 < goalGrade <= 100
    // EFFECTS: Constructs a course with a given courseCode, credits, and goalGrade.
    // sets finalGrade to 0, sets completed to false, creates an empty list of
    // Assesments for courseAssesments,
    // creates an empty list of Strings for keyTakeAways
    public Course(String courseCode, int credits, int goalGrade) {
        this.courseCode = courseCode;
        this.credits = credits;
        this.goalGrade = goalGrade;
        this.finalGrade = 0;
        this.completed = false;
        this.courseAssesments = new ArrayList<Assesment>();
        this.keyTakeAways = new ArrayList<String>();
        this.courseDueDates = new ArrayList<LocalDateTime>();
    }

    // REQUIRES: 0 < courseWeight <= 100, assesment is a date with a time
    // MODIFIES: this
    // EFFECTS: checks if the assesment is contained in courseAssesments using title
    // and if it is return false,
    // otherwise adds the assesment to courseAssesments and returns true
    public boolean addNewAssesment(String title, int courseWeight, String assesmentTime) {
        ArrayList<String> assesmentTitleList = new ArrayList<>();
        for (Assesment assesment : this.courseAssesments) {
            assesmentTitleList.add(assesment.getTitle());
        }
        if (!assesmentTitleList.contains(title)) {
            Assesment newAssesment = new Assesment(title, courseWeight, assesmentTime);
            this.courseAssesments.add(newAssesment);
            EventLog.getInstance().logEvent(new Event("Successfully Added Assesment: " + title));
            return true;
        } else {
            EventLog.getInstance().logEvent(new Event("Failed to add Duplicate Assesment: " + title));
            return false;
        }
    }

    // MODIFIES: this
    // EFFECTS: adds assesment to courseAssesments.
    // For usage in persistence package only!
    public void addAssesmentPersistence(Assesment assesment) {
        this.courseAssesments.add(assesment);
    }

    // MODIFIES: this
    // EFFECTS: checks if the takeAway is contained in keyTakeAways and if it is do
    // nothing,
    // otherwise adds the takeAway to keyTakeAways
    public void addKeyTakeAway(String takeAway) {
        if (!this.keyTakeAways.contains(takeAway)) {
            this.keyTakeAways.add(takeAway);
        }
    }

    // MODIFIES: this
    // EFFECTS: checks if the assesment is contained in courseAssesments using title
    // and if it is
    // remove it from courseAssesments, otherwise do nothing
    public void removeAssesment(String title) {
        Iterator<Assesment> assesmentIterator = this.courseAssesments.iterator();
        // Learned how to use an iterator from source:
        // https://www.w3schools.com/java/java_iterator.asp
        while (assesmentIterator.hasNext()) {
            Assesment currentAssesment = assesmentIterator.next();
            if (currentAssesment.getTitle().equals(title)) {
                assesmentIterator.remove();
                EventLog.getInstance().logEvent(new Event("Successfully Removed Assesment: " + title));
            }

        }
    }

    // MODIFIES: this
    // EFFECTS: checks if the takeAway is contained in keyTakeAways and if it is
    // remove it from keyTakeAways,
    // otherwise do nothing
    public void removeKeyTakeAway(String takeAway) {
        if (this.keyTakeAways.contains(takeAway)) {
            this.keyTakeAways.remove(takeAway);
        }
    }

    // MODIFIES: this
    // EFFECTS: iterates through courseAssesments and adds the due dates to the list
    // of courseDueDates
    public void updateCourseDueDates() {
        ArrayList<LocalDateTime> currentCourseDueDates = new ArrayList<>();
        for (Assesment assesment : this.courseAssesments) {
            currentCourseDueDates.add(assesment.getAssesmentTime());
        }
        this.courseDueDates = currentCourseDueDates;
    }

    public void setNewGoalGrade(int goalGrade) {
        this.goalGrade = goalGrade;
        EventLog.getInstance().logEvent(new Event("Edited Goal Grade of " + courseCode + " to: " + goalGrade));
    }

    public void setNewCourseCode(String courseCode) {
        EventLog.getInstance().logEvent(new Event("Edited Course Code from " + this.courseCode + " to " + courseCode));
        this.courseCode = courseCode;
    }

    public void setFinalGrade(int finalGrade, boolean eventLog) {
        this.finalGrade = finalGrade;
        if (eventLog) {
            EventLog.getInstance().logEvent(new Event("Edited Final Grade of " + courseCode + " to: " + finalGrade));
        }
    }

    public void setNewCredits(int credits) {
        this.credits = credits;
        EventLog.getInstance().logEvent(new Event("Edited Credits of " + courseCode + " to: " + credits));
    }

    public void setCompleted() {
        this.completed = true;
        EventLog.getInstance().logEvent(new Event(courseCode + "'s Completion Status Set to: " + this.completed));
    }

    public void setCompletedOrNot(boolean completed, boolean eventLog) {
        this.completed = completed;
        if (eventLog) {
            EventLog.getInstance().logEvent(new Event(courseCode + "'s Completion Status Set to: " + this.completed));
        }
    }

    public int getGoalGrade() {
        return this.goalGrade;
    }

    public int getFinalGrade() {
        return this.finalGrade;
    }

    public boolean getCompleted() {
        return this.completed;
    }

    public String getCourseCode() {
        return this.courseCode;
    }

    public int getCredits() {
        return this.credits;
    }

    public ArrayList<Assesment> getCourseAssesments() {
        return this.courseAssesments;
    }

    public ArrayList<String> getKeyTakeAways() {
        return this.keyTakeAways;
    }

    public ArrayList<LocalDateTime> getCourseDueDates() {
        updateCourseDueDates();
        return this.courseDueDates;
    }

    // REQUIRES: index => 0
    // EFFECTS: returns a single Assesment from courseAssesments at the given index
    // in Courses
    public Assesment getSingularAssesment(int index) {
        return this.courseAssesments.get(index);
    }

    // The methods toJson and academicSessionsToJson were implemented using
    // JsonSerializationDemo as a template

    // MODIFES: JSON_STORE
    // EFFECTS: returns Course as a JSONObject
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("courseCode", courseCode);
        json.put("credits", credits);
        json.put("finalGrade", finalGrade);
        json.put("goalGrade", goalGrade);
        json.put("completed", completed);
        json.put("courseAssesments", assesmentsToJson());
        return json;
    }

    // MODIFIES: JSON_STORE
    // EFFECTS: returns courseAssesments in this course as a JSON array
    private JSONArray assesmentsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Assesment assesment : courseAssesments) {
            jsonArray.put(assesment.toJson());
        }

        return jsonArray;
    }


}
