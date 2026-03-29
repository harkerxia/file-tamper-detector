package model;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Storable;

/**
 * Represents a specific file path or folder path to be monitored.
 * Maintains a history baseline of all snapshots taken over time.
 */
public class WatchTarget implements Storable {
    private String path;
    private List<Snapshot> baseline;

    // REQUIRES: path is not null
    // EFFECTS: Initializes a watch target with the given path and an empty history.
    public WatchTarget(String path) throws Exception {
        File file = new File(path);
        if (!file.exists()) {
            throw new IOException("File or directory not found: " + path);
        }
        this.path = path;
        this.baseline = new ArrayList<Snapshot>();
        this.takeSnapshot();
    }

    // REQUIRES: path is not null
    // EFFECTS: Initializes a watch target with the given path and an empty history if not restoring,
    // otherwise initializes with the given path and an empty history.
    public WatchTarget(String path, boolean isRestoring) {
        this.path = path;
        this.baseline = new ArrayList<Snapshot>();
    }

    // MODIFIES: this
    // EFFECTS: Adds an existing snapshot to the baseline
    public void addRestoredSnapshot(Snapshot snapshot) {
        this.baseline.add(snapshot);
    }

    // EFFECTS: Returns the file or folder path of this watch target.
    public String getPath() {
        return this.path;
    }

    // EFFECTS: Returns the baseline snapshots of this watch target.
    public List<Snapshot> getBaseline() {
        return new ArrayList<>(baseline);
    }

    // MODIFIES: this
    // EFFECTS: Takes a snapshot of the current state of the files for the watchTarget,
    //          adds it to the baseline, and returns the snapshot took.
    public Snapshot takeSnapshot() throws Exception {
        File file = new File(this.path);
        long lastModified = file.lastModified();
        String hash = computeHash(this.path);
        Snapshot snapshot = new Snapshot(this.path, hash, lastModified);
        this.baseline.add(snapshot);
        EventLog.getInstance().logEvent(new Event("Took new snapshot for target: " + this.path));
        return snapshot;
    }

    // EFFECTS: Compares the current state of files in the path against the baseline
    //          and returns a list of strings describing any changes (deleted, modified).
    public List<String> checkIntegrity() throws Exception {
        EventLog.getInstance().logEvent(new Event("Checked integrity for target: " + this.path));
        List<String> report = new ArrayList<>();

        File file = new File(this.path);
        if (file.exists()) {
            takeSnapshot();
        }

        for (int i = 0; i < baseline.size() - 1; i++) {
            Snapshot oldSnapshot = baseline.get(i);
            Snapshot newSnapshot = baseline.get(i + 1);
            if (!oldSnapshot.getHash().equals(newSnapshot.getHash())) {
                report.add("Modified between " + oldSnapshot.getReadableLastModified()
                        + " and " + newSnapshot.getReadableLastModified());
            }
        }
        
        File newFile = new File(this.path);
        if (!newFile.exists()) {
            report.add("Deleted after " + baseline.get(baseline.size() - 1).getReadableLastModified());
        }
        return report;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("path", this.path);
        JSONArray jsonArray = new JSONArray();
        for (Snapshot snapshot : baseline) {
            jsonArray.put(snapshot.toJson());
        }
        json.put("baseline", jsonArray);
        return json;
    }

    /* --- PRIVATE HELPER METHODS --- */

    // REQUIRES: path exists and is either a file or directory
    // EFFECTS: Computes hash for either file or directory.
    private String computeHash(String path) throws Exception {
        File file = new File(path);
        if (file.isDirectory()) {
            return computeDirectoryHash(file);
        } else {
            return computeFileHash(file);
        }
    }

    // REQUIRES: file exists and is a file
    // EFFECTS: Returns SHA-256 hash of file content.
    private String computeFileHash(File file) throws Exception {
        byte[] content = Files.readAllBytes(file.toPath());
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        return toHex(digest.digest(content));
    }

    // REQUIRES: dir exists and is a directory
    // EFFECTS: Returns SHA-256 hash of directory structure and contents.
    private String computeDirectoryHash(File dir) throws Exception {
        File[] children = dir.listFiles();
        
        Arrays.sort(children, Comparator.comparing(File::getName));
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        for (File child : children) {
            String childHash = computeHash(child.getPath());  // Trust Natural Recursion!
            digest.update(child.getName().getBytes());
            digest.update(childHash.getBytes());
        }

        return toHex(digest.digest());
    }

    // EFFECTS: Converts byte array to hex string
    private String toHex(byte[] hash) {
        char[] hexChars = {'0','1','2','3','4','5','6','7','8','9','a','b','c','d','e','f'};
        char[] hexResult = new char[hash.length * 2];
        for (int i = 0; i < hash.length; i++) {
            int v = hash[i] & 0xFF;
            hexResult[i * 2] = hexChars[v >>> 4];
            hexResult[i * 2 + 1] = hexChars[v & 0x0F];
        }
        return new String(hexResult);
    }
}
