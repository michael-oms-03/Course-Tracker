package persistence;

import org.json.JSONObject;
// The methods in this interface were implemented using JsonSerializationDemo as a template

// Represents an inferace for each class in the model package to implement toJson() method 
public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
