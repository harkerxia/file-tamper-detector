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
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // REQUIRES: watchList is not null
    // MODIFIES: this
    // EFFECTS: writes JSON representation of watchlist to file
    public void write(WatchList watchList) {
        JSONObject json = watchList.toJson();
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
