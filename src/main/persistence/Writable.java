package persistence;

import org.json.JSONObject;

// Referenced from the JsonSerializationDemo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationD

public interface Writable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}