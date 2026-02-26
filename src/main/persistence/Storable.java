package persistence;

import org.json.JSONObject;

public interface Storable {
    // EFFECTS: returns this as a JSON object
    JSONObject toJson();
}