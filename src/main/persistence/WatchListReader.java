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
        this.source = source;
    }

    // EFFECTS: reads watchlist from file and returns it;
    // throws IOException if an error occurs reading data from file
    public WatchList read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseWatchList(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses watchlist from JSON object and returns it
    private WatchList parseWatchList(JSONObject jsonObject) {
        WatchList watchList = new WatchList();
        addWatchTargets(watchList, jsonObject);
        return watchList;
    }

    // MODIFIES: watchList
    // EFFECTS: parses watch targets from JSON object and adds them to watchList
    private void addWatchTargets(WatchList watchList, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("targets");
        for (Object json : jsonArray) {
            JSONObject nextWatchTarget = (JSONObject) json;
            addWatchTarget(watchList, nextWatchTarget);
        }
    }

    // MODIFIES: watchList
    // EFFECTS: parses watch target from JSON object and adds it to watchList
    private void addWatchTarget(WatchList watchList, JSONObject jsonObject) {
        String path = jsonObject.getString("path");
        WatchTarget watchTarget = new WatchTarget(path, true);
        addSnapshots(watchTarget, jsonObject);
        watchList.addWatchTarget(watchTarget);
    }

    // MODIFIES: watchTarget
    // EFFECTS: parses baseline (snapshots) from JSON object and adds them to WatchTarget
    private void addSnapshots(WatchTarget watchTarget, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("baseline");
        for (Object json : jsonArray) {
            JSONObject nextSnapshot = (JSONObject) json;
            addSnapshot(watchTarget, nextSnapshot);
        }
    }

    // MODIFIES: watchTarget
    // EFFECTS: parses a single snapshot from JSON object and adds it to WatchTarget
    private void addSnapshot(WatchTarget watchTarget, JSONObject jsonObject) {
        String path = jsonObject.getString("path");
        String hash = jsonObject.getString("hash");
        long lastModified = jsonObject.getLong("lastModified");
        long createTime = jsonObject.getLong("createTime");
        Snapshot snapshot = new Snapshot(path, hash, lastModified, createTime);
        watchTarget.addRestoredSnapshot(snapshot);
    }
}
