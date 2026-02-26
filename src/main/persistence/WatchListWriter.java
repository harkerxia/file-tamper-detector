package persistence;

import model.WatchList;
import org.json.JSONObject;

import java.io.*;

// Represents a writer that writes WatchList to JSON data stored in file
// NOTE: This class is modeled after the JsonWriter class in the 
// JsonSerializationDemo provided by UBC CPSC 210.
public class WatchListWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS: constructs writer to write to destination file
    public WatchListWriter(String destination) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of watchlist to file
    public void write(WatchList watchList) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    private void saveToFile(String json) {
        // stub
    }
}
