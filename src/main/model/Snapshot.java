package model;

import java.util.Date;

/**
 * Represents a snapshot of a file at a specific point of time.
 * Includes the file path, cryptographic hash, last modified timestamp, and creation time.
 */
public class Snapshot {
    private String filePath;
    private String hash;
    private long lastModified;
    private long createTime;

    // REQUIRES: filePath and hash are not null
    // EFFECTS: Initializes a snapshot with the given file path, hash, and last modified time.
    public Snapshot(String filePath, String hash, long lastModified) {
        this.filePath = filePath;
        this.hash = hash;
        this.lastModified = lastModified;
        this.createTime = System.currentTimeMillis();
    }

    // EFFECTS: Returns the file path of this snapshot.
    public String getFilePath() {
        return this.filePath;
    }

    // EFFECTS: Returns the hash of this snapshot.
    public String getHash() {
        return this.hash;
    }

    // EFFECTS: Returns the last modified time of the file in this snapshot.
    public long getLastModified() {
        return this.lastModified;
    }

    // EFFECTS: Returns the time when this snapshot was taken.
    public long getCreateTime() {
        return this.createTime;
    }

    // EFFECTS: Returns a human-readable string representation of the last modified time.
    public String getReadableLastModified() {
        return new Date(lastModified).toString();
    }

    // EFFECTS: Returns a string representation of the snapshot for debugging/display.
    @Override
    public String toString() {
        return "Snapshot{path=\"" + filePath + "\", hash=\"" + hash + "\", time=" + lastModified + "}";
    }
}
