package model;

import java.util.ArrayList;

// Represents an Academic Session having session, year, term, sessionAverage, sessionCredits, 
// and a list of courses called courses
public class AcademicSession {
    private String session;
    private int year;
    private int term;
    private ArrayList<Course> courses;
    private double sessionAverage;
    private int sessionCredits;

    // REQUIRES: year > 0, 1 <= term <= 2
    // EFFECTS: constructs an AcademicSession with a given session, year, and term that are passed as parameters. 
    // creates an empty list of courses and sets sessionAverage and sessionCredits to 0.
    public AcademicSession(String session, int year, int term) {
        // stub
    }

    // REQUIRES: credits > 0, 0 < goalGrade <= 100
    // MODIFIES: this
    // EFFECTS: checks if course is contained in courses using parameter courseCode if it is do nothing,
    // otherwise adds course to courses and updates sessionAverage and sessionCredits
    public void addCourse(String courseCode, int credits, int goalGrade) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: checks if course is contained in courses using parameter courseCode if it is 
    // remove course from courses and updates sessionAverage and sessionCredits, otherwise do nothing
    public void removeCourse(String courseCode) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: iterates through courses and checks each course for completed status, if completed adds course to
    // a new list and if not completed goes to next course, then calculates the average grade of completed courses
    // and sets sessionAverage to this value
    public void updateSessionAverage() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: iterates through courses and adds the course credits to a local variable once the list is completed
    // it sets sessionCredits to the local credits variable
    public void updateSessionCredits() {
        //stub
    }

    public void setNewSession(String session) {
        //stub
    }

    public void setNewYear(int year) {
        //stub
    }

    public void setNewTerm(int term) {
        //stub
    }

    public String getSession() {
        //stub
        return session;
    }

    public int getYear() {
        //stub
        return 1;
    }

    public int getTerm() {
        //stub
        return 1;
    }

    public ArrayList<Course> getCourses() {
        //stub
        return courses;
    }

    public double getSessionAverage() {
        //stub
        return 1.1;
    }

    public int getSessionCredits() {
        //stub
        return 1;
    }

    // REQUIRES: index => 0
    // EFFECTS: returns a single course from courses at the given index in Courses
    public Course getSingularCourse(int index) {
        //stub
        Course stubCourse = new Course("Course", 1, 34);
        return stubCourse;
    }
}
