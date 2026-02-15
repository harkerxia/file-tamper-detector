package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a specific file path or folder path to be monitored.
 * Maintains a history baseline of all snapshots taken over time.
 */
public class WatchTarget {
    private String path;
    private List<Snapshot> baseline;

    // REQUIRES: path is not null
    // EFFECTS: Initializes a watch target with the given path and an empty history.
    public WatchTarget(String path) {
        this.path = path;  // stub
        this.baseline = new ArrayList<Snapshot>();  // stub
     }

    // EFFECTS: Returns the file or folder path of this watch target.
    public String getPath() {
        return this.path;  // stub
    }

    // EFFECTS: Returns the baseline snapshots of this watch target.
    public List<Snapshot> getBaseline() {
        return new ArrayList<>(baseline);  // stub
    }

    // MODIFIES: this
    // EFFECTS: Takes a snapshot of the current state of the files at the watch target and updates the baseline.
    public Snapshot takeSnapshot() {
        return null;  // stub
    }

    // EFFECTS: Compares the current state of files in the path against the baseline
    //          and returns a list of strings describing any changes (added, deleted, modified).
    //          Returns an empty list if no changes are detected.
    public List<String> checkIntegrity() {
        List<String> report = new ArrayList<String>();
        return report;  // stub
    }
}
