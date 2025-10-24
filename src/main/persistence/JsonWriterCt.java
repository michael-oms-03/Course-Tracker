package persistence;

import org.json.*;

import model.UniversitySessions;


import java.io.*;
// The methods in this class were implemented using JsonSerializationDemo as a template

// Represents a writer that writes a JSON file from UniversitySessions
public class JsonWriterCt {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS: constructs writer to write to destination file
    public JsonWriterCt(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of UniversitySessions to file
    public void write(UniversitySessions uniSession) {
        JSONObject json = uniSession.toJson();
        saveToFile(json.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        writer.print(json);
    }
}





