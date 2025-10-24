package persistence;

import org.json.JSONObject;

// Represents an inferace for each class in the model package to implement toJson() method 
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
