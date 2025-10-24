package model;


import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents all AcademicSessions with as a foundation for the rest of the classes to interact
public class UniversitySessions implements Writable {
    private ArrayList<AcademicSession> academicSessionList;
  
    // EFFECTS: constructs the main foundation for the application and contains a list of AcademicSessions
    // that is initially an empty ArrayList of AcademicSessions
    public UniversitySessions() {
        this.academicSessionList = new ArrayList<AcademicSession>();
    }

    // REQUIRES: year > 0, 1 <= term <= 2
    // MODIFIES: this
    // EFFECTS: checks to see if an AcademicSession is already in academicSessionList using parameter session, 
    // and if so do nothing and return false, otherwise add a academicSession to academicSessionList and return true
    public boolean addAcademicSession(String session, int year, int term) {
        ArrayList<String> sessionList = new ArrayList<>();
        for (AcademicSession academicSession : this.academicSessionList) {
            sessionList.add(academicSession.getSession());
        }
        if (!sessionList.contains(session)) {
            AcademicSession newAcademicSession = new AcademicSession(session, year, term);
            this.academicSessionList.add(newAcademicSession);
            return true;
        } else {
            return false;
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
    

    // The methods toJson and academicSessionsToJson were implemented using JsonSerializationDemo as a template

    // MODIFES: JSON_STORE
    // EFFECTS: returns academicSessionList in as a JSONObject
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("academicSessionList", academicSessionsToJson());
        return json;
    }

    // MODIFES: JSON_STORE
    // EFFECTS: returns academicSessionList in this UniversitySessions as a JSON array
    private JSONArray academicSessionsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (AcademicSession academicSession : academicSessionList) {
            jsonArray.put(academicSession.toJson());
        }

        return jsonArray;
    }

}
