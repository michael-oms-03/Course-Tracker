package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

// Represents all AcademicSessions with functionallity for all of these sessions as a group
public class UniversitySessions {
    private ArrayList<AcademicSession> academicSessionList;
    private double cumulativeAverage;

    // EFFECTS: constructs the main foundation for the application and contains a list of AcademicSessions
    // that is initially an empty ArrayList, also has a field for cumulativeAverage that is initially set to 0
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

    // MODIFES: this
    // EFFECTS: iterates through each AcademicSession And then iterates through each Course and then checks each
    // Course for completed status and if it is completed take the final grade and add it to variable totalAverage
    // then after all AcademicSessions are iterated through calculate cumulative average and update it
    public void updateCumulativeAverage() {
        //stub
    }

    public ArrayList<AcademicSession> getAcademicSessionsList() {
        //stub
        return academicSessionList;
    }

    public double getCumulativeAverage () {
        //stub
        return 1.1;
    }
}
