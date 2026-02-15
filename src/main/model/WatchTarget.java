package model;

import java.util.ArrayList;
import java.util.List;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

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
        this.takeSnapshot();  // stub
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
    // EFFECTS: Takes a snapshot of the current state of the files at the watch target,
    //          adds it to the baseline, and returns the new snapshot.
    public Snapshot takeSnapshot() {
        Snapshot snapshot = new Snapshot(path, computeFileHash(path), System.currentTimeMillis());  // stub
        baseline.add(snapshot);  // stub
        return snapshot;  // stub
    }

    // REQUIRES: filePath is a valid path to a file that can be read.
    // EFFECTS: Computes the SHA-256 hash of the file at the given path.
    private String computeFileHash(String filePath) {
        return "Hash";  // stub
    }

    // EFFECTS: Compares the current state of files in the path against the baseline
    //          and returns a list of strings describing any changes (added, deleted, modified).
    //          Returns an empty list if no changes are detected.
    public List<String> checkIntegrity() {
        List<String> report = new ArrayList<String>();  // stub
        return report;  // stub
    }
}
