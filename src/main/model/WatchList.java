package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a list of watch targets to be monitored.
 */
public class WatchList {
    private List<WatchTarget> watchTargets;

    // EFFECTS: Initializes an empty watch list.
    public WatchList() {
        this.watchTargets = new ArrayList<>();  // stub
    }

    // REQUIRES: watchTarget is not null
    // MODIFIES: this
    // EFFECTS: Adds a watch target to the watch list.
    public void addWatchTarget(WatchTarget watchTarget) {
        watchTargets.add(watchTarget);  // stub
    }

    // REQUIRES: watchTarget is not null
    // MODIFIES: this
    // EFFECTS: Removes a watch target from the watch list.
    public void removeWatchTarget(WatchTarget watchTarget) {
        watchTargets.remove(watchTarget);  // stub
    }

    // EFFECTS: Returns a list of all watch targets in the watch list.
    public List<WatchTarget> getWatchTargets() {
        return watchTargets;  // stub
    }
}