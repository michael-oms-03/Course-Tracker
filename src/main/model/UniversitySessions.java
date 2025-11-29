package model;

import java.util.ArrayList;
import java.util.Iterator;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents all AcademicSessions with as a foundation for the rest of the classes to interact
public class UniversitySessions implements Writable {
    private ArrayList<AcademicSession> academicSessionList; // 0..*

    // EFFECTS: constructs the main foundation for the application and contains a
    // list of AcademicSessions
    // that is initially an empty ArrayList of AcademicSessions
    public UniversitySessions() {
        this.academicSessionList = new ArrayList<AcademicSession>();
    }

    // REQUIRES: year > 0, 1 <= term <= 2
    // MODIFIES: this
    // EFFECTS: checks to see if an AcademicSession is already in
    // academicSessionList using parameter session,
    // and if so do nothing and return false, otherwise add a academicSession to
    // academicSessionList and return true
    public boolean addAcademicSession(String session, int year, int term) {
        ArrayList<String> sessionList = new ArrayList<>();
        for (AcademicSession academicSession : this.academicSessionList) {
            sessionList.add(academicSession.getSession());
        }
        if (!sessionList.contains(session)) {
            AcademicSession newAcademicSession = new AcademicSession(session, year, term);
            this.academicSessionList.add(newAcademicSession);
            EventLog.getInstance().logEvent(new Event("Successfully Added Academic Session: " + session));
            return true;
        } else {
            EventLog.getInstance().logEvent(new Event("Failed to add Duplicate Academic Session: " + session));
            return false;
        }

    }

    // MODIFIES: this
    // EFFECTS: checks if session is contained in academicSessionList using
    // parameter session
    // if it is remove AcademicSession from academicSessionList otherwise do nothing
    public void removeAcademicSession(String session) {
        Iterator<AcademicSession> sessionIterator = this.academicSessionList.iterator();
        while (sessionIterator.hasNext()) {
            AcademicSession currentSession = sessionIterator.next();
            if (currentSession.getSession().equals(session)) {
                sessionIterator.remove();
                EventLog.getInstance().logEvent(new Event("Successfully Removed Academic Session: " + session));
            }
        }
    }

    // MODIFIES: this
    // EFFECTS: adds an academic session to academicSessionList.
    // for usage in persistence package only!
    public void addAcademicSessionPersistence(AcademicSession academicSession) {
        this.academicSessionList.add(academicSession);
    }

    public ArrayList<AcademicSession> getAcademicSessionsList() {
        return this.academicSessionList;
    }

    // The methods toJson and academicSessionsToJson were implemented using
    // JsonSerializationDemo as a template

    // MODIFES: JSON_STORE
    // EFFECTS: returns academicSessionList in as a JSONObject
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("academicSessionList", academicSessionsToJson());
        EventLog.getInstance().logEvent(new Event("Current Course Tracker Data Saved to courseTracker.json"));
        return json;
    }

    // MODIFES: JSON_STORE
    // EFFECTS: returns academicSessionList in this UniversitySessions as a JSON
    // array
    private JSONArray academicSessionsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (AcademicSession academicSession : academicSessionList) {
            jsonArray.put(academicSession.toJson());
        }
        return jsonArray;
    }


}
