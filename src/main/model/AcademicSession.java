package model;

import java.util.ArrayList;
import java.util.Iterator;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

import java.time.LocalDateTime;

// Represents an Academic Session having session, year, term, sessionAverage, sessionCredits, 
// and a list of courses called courses
public class AcademicSession implements Writable {
    private String session;
    private int year;
    private int term;
    private ArrayList<Course> courses; // 0..*
    private double sessionAverage;
    private int sessionCredits;
    private ArrayList<LocalDateTime> sessionDueDates;

    // REQUIRES: year > 0, 1 <= term <= 2
    // EFFECTS: constructs an AcademicSession with a given session, year, and term
    // that are passed as parameters.
    // creates an empty list of courses and sets sessionAverage and sessionCredits
    // to 0.
    public AcademicSession(String session, int year, int term) {
        this.session = session;
        this.year = year;
        this.term = term;
        this.courses = new ArrayList<Course>();
        this.sessionAverage = 0;
        this.sessionCredits = 0;
        this.sessionDueDates = new ArrayList<LocalDateTime>();
    }

    // REQUIRES: credits > 0, 0 < goalGrade <= 100
    // MODIFIES: this
    // EFFECTS: checks if course is contained in courses using parameter courseCode
    // return false,
    // otherwise adds course to courses and updates sessionAverage, sessionCredits,
    // sessionDueDates and returns true
    public boolean addCourse(String courseCode, int credits, int goalGrade) {
        ArrayList<String> courseCodeList = new ArrayList<>();
        for (Course course : this.courses) {
            courseCodeList.add(course.getCourseCode());
        }
        if (!courseCodeList.contains(courseCode)) {
            Course newCourse = new Course(courseCode, credits, goalGrade);
            this.courses.add(newCourse);
            updateSessionAverage();
            updateSessionCredits();
            updateSessionDueDates();
            EventLog.getInstance().logEvent(new Event("Successfully Added Course: " + courseCode));
            return true;
        } else {
            EventLog.getInstance().logEvent(new Event("Failed to add Duplicate Course: " + courseCode));
            return false;
        }
    }

    // MODIFIES: this
    // EFFECTS: adds course to courses and updates sessionAverage, sessionCredits,
    // sessionDueDates.
    // for usage in persistence package only!
    public void addCoursePersistence(Course course) {
        this.courses.add(course);
        updateSessionAverage();
        updateSessionCredits();
        updateSessionDueDates();
    }

    // MODIFIES: this
    // EFFECTS: checks if course is contained in courses using parameter courseCode
    // if it is
    // remove course from courses and updates sessionAverage and sessionCredits,
    // otherwise do nothing
    public void removeCourse(String courseCode) {
        Iterator<Course> courseIterator = this.courses.iterator();
        while (courseIterator.hasNext()) {
            Course currentCourse = courseIterator.next();
            if (currentCourse.getCourseCode().equals(courseCode)) {
                courseIterator.remove();
                EventLog.getInstance().logEvent(new Event("Successfully Removed Course: " + courseCode));
                updateSessionAverage();
                updateSessionCredits();
                updateSessionDueDates();
            }

        }

    }

    // MODIFIES: this
    // EFFECTS: iterates through courses and checks each course for completed
    // status, if completed adds course to
    // a new list and if not completed goes to next course, then calculates the
    // average grade of completed courses
    // and sets sessionAverage to this value
    public void updateSessionAverage() {
        double totalGrade = 0;
        double completedCourses = 0;
        for (Course course : this.courses) {
            if (course.getCompleted()) {
                totalGrade += course.getFinalGrade();
                completedCourses++;
            }
        }
        if (completedCourses != 0) {
            this.sessionAverage = totalGrade / completedCourses;
        }

    }

    // MODIFIES: this
    // EFFECTS: iterates through courses and adds the course credits to a local
    // variable once the list is completed
    // it sets sessionCredits to the local credits variable
    public void updateSessionCredits() {
        int totalCredits = 0;
        for (Course course : this.courses) {
            totalCredits += course.getCredits();
        }
        this.sessionCredits = totalCredits;
    }

    // MODIFIES: this
    // EFFECTS: iterates through courses and takes the lists of courseDueDates and
    // combines them into a single
    // list of sessionDueDates
    public void updateSessionDueDates() {
        // stub
        ArrayList<LocalDateTime> currentSessionDueDates = new ArrayList<>();
        for (Course course : this.courses) {
            for (Assesment assesment : course.getCourseAssesments()) {
                currentSessionDueDates.add(assesment.getAssesmentTime());
            }
        }
        this.sessionDueDates = currentSessionDueDates;
    }

    public void setNewSession(String session) {
        EventLog.getInstance().logEvent(new Event("Edited Session Title from " + this.session + " to " + session));
        this.session = session;
    }

    public void setNewYear(int year) {
        this.year = year;
        EventLog.getInstance().logEvent(new Event("Edited Year of " + this.session + " to: " + year));
    }

    public void setNewTerm(int term) {
        this.term = term;
        EventLog.getInstance().logEvent(new Event("Edited Term of " + this.session + " to: " + term));
    }

    public String getSession() {
        return this.session;
    }

    public int getYear() {
        return this.year;
    }

    public int getTerm() {
        return this.term;
    }

    public ArrayList<Course> getCourses() {
        return this.courses;
    }

    public double getSessionAverage() {
        return this.sessionAverage;
    }

    public int getSessionCredits() {
        return this.sessionCredits;
    }

    // REQUIRES: index => 0
    // EFFECTS: returns a single course from courses at the given index in Courses
    public Course getSingularCourse(int index) {
        return this.courses.get(index);
    }

    public ArrayList<LocalDateTime> getSessionDueDates() {
        updateSessionDueDates();
        return this.sessionDueDates;
    }

    // The methods toJson and academicSessionsToJson were implemented using
    // JsonSerializationDemo as a template

    // MODIFES: JSON_STORE
    // EFFECTS: returns academicSession as a JSONObject
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("session", session);
        json.put("year", year);
        json.put("term", term);
        json.put("sessionAverage", sessionAverage);
        json.put("sessionCredits", sessionCredits);
        json.put("courses", coursesToJson());
        return json;
    }

    // MODIFIES: JSON_STORE
    // EFFECTS: returns courses in this AcademicSession as a JSON array
    private JSONArray coursesToJson() {
        JSONArray jsonArray = new JSONArray();
        for (Course course : courses) {
            jsonArray.put(course.toJson());
        }
        return jsonArray;
    }


}
