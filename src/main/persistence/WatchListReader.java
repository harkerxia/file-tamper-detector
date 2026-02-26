package persistence;

import model.Snapshot;
import model.WatchTarget;
import model.WatchList;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// Represents a reader that reads WatchList from JSON data stored in file
// NOTE: This class is modeled after the JsonReader class in the 
// JsonSerializationDemo provided by UBC CPSC 210.
public class WatchListReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public WatchListReader(String source) {
        // stub
    }

    // EFFECTS: reads watchlist from file and returns it;
    // throws IOException if an error occurs reading data from file
    public WatchList read() throws IOException {
        // stub
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        // stub
    }

    // EFFECTS: parses watchlist from JSON object and returns it
    private WatchList parseWatchList(JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: watchList
    // EFFECTS: parses watch targets from JSON object and adds them to watchList
    private void addWatchTargets(WatchList watchList, JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: watchList
    // EFFECTS: parses watch target from JSON object and adds it to watchList
    private void addWatchTarget(WatchList watchList, JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: target
    // EFFECTS: parses baseline (snapshots) from JSON object and adds them to WatchTarget
    private void addSnapshots(WatchTarget target, JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: target
    // EFFECTS: parses a single snapshot from JSON object and adds it to WatchTarget
    private void addSnapshot(WatchTarget target, JSONObject jsonObject) {
        // stub
    }
}
