package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a specific file path or folder path to be monitored.
 * Stores a baseline snapshot of the files to compare for integrity checks.
 */
public class WatchTarget {
    private String path;
    private List<FileSnapshot> baseline;

    // REQUIRES: path is not null
    // EFFECTS: Initializes a watch target with the given path.
    public WatchTarget(String path) {
        this.path = path;  // stub
        this.baseline = new ArrayList<FileSnapshot>();  // stub
     }

    // EFFECTS: Returns the file or folder path of this watch target.
    public String getPath() {
        return this.path;  // stub
    }

    // EFFECTS: Returns the baseline snapshots of this watch target.
    public List<FileSnapshot> getBaseline() {
        return new ArrayList<>(baseline);  // stub
    }

    // MODIFIES: this
    // EFFECTS: Takes a snapshot of the current state of the files at the watch target and updates the baseline.
    public void takeSnapshot() {
        // stub
    }

    // EFFECTS: Compares the current state of files in the path against the baseline
    //          and returns a list of strings describing any changes (added, deleted, modified).
    //          Returns an empty list if no changes are detected.
    public List<String> checkIntegrity() {
        List<String> report = new ArrayList<String>();
        return report;  // stub
    }
}
