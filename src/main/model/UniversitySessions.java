package model;


import java.util.ArrayList;

// Represents all AcademicSessions with as a foundation for the rest of the classes to interact
public class UniversitySessions {
    private ArrayList<AcademicSession> academicSessionList;


    // EFFECTS: constructs the main foundation for the application and contains a list of AcademicSessions
    // that is initially an empty ArrayList
    public UniversitySessions() {
        //stub
    }

    // REQUIRES: year > 0, 1 <= term <= 2
    // MODIFIES: this
    // EFFECTS: checks to see if an AcademicSession is already in academicSessionList using parameter session, 
    // and if so do nothing, otherwise add a new academicSession to academicSessionList then updates cumulativeAverage
    public void addAcademicSession(String session, int year, int term) {
        //stub
    }

    public ArrayList<AcademicSession> getAcademicSessionsList() {
        //stub
        return academicSessionList;
    }

}
