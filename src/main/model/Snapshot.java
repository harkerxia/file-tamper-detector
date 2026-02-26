package model;

import java.util.Date;

import org.json.JSONObject;

import persistence.Storable;

/**
 * Represents a snapshot of a file at a specific point of time.
 * Includes the file path, cryptographic hash, last modified timestamp, and creation time.
 */
public class Snapshot implements Storable {
    private String path;
    private String hash;
    private long lastModified;
    private long createTime;

    // REQUIRES: filePath and hash are not null
    // EFFECTS: Initializes a snapshot with the given file path, hash, and last modified time.
    public Snapshot(String filePath, String hash, long lastModified) {
        this.path = filePath;
        this.hash = hash;
        this.lastModified = lastModified;
        this.createTime = System.currentTimeMillis();
    }

    // REQUIRES: filePath and hash are not null
    // EFFECTS: Initializes a snapshot from JSON data and retains original createTime
    public Snapshot(String filePath, String hash, long lastModified, long createTime) {
        this.path = filePath;
        this.hash = hash;
        this.lastModified = lastModified;
        this.createTime = createTime;
    }

    // EFFECTS: Returns the file path of this snapshot.
    public String getPath() {
        return this.path;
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
        return "Snapshot{path=\"" + path + "\", hash=\"" + hash + "\", time=" + lastModified + "}";
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("path", path);
        json.put("hash", hash);
        json.put("lastModified", lastModified);
        json.put("createTime", createTime);
        return json;
    }
}
