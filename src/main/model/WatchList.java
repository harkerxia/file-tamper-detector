package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Storable;

/**
 * Represents a list of watch targets to be monitored.
 */
public class WatchList implements Storable {
    private List<WatchTarget> watchList;

    // EFFECTS: Initializes an empty watch list.
    public WatchList() {
        this.watchList = new ArrayList<WatchTarget>();
    }

    // REQUIRES: watchTarget is not null
    // MODIFIES: this
    // EFFECTS: Adds a watch target to the watch list if it is not already present.
    public void addWatchTarget(WatchTarget watchTarget) {
        for (WatchTarget existingTarget : this.watchList) {
            if (existingTarget.getPath().equals(watchTarget.getPath())) {
                return;
            }
        }
        this.watchList.add(watchTarget);
        EventLog.getInstance().logEvent(new Event("Added watch target to watch list: " + watchTarget.getPath()));
    }

    // REQUIRES: watchList contains watchTarget
    // MODIFIES: this
    // EFFECTS: Removes a watch target from the watch list.
    public void removeWatchTarget(WatchTarget watchTarget) {
        watchList.remove(watchTarget);
        EventLog.getInstance().logEvent(new Event("Removed watch target from watch list: " + watchTarget.getPath()));
    }

    // EFFECTS: Returns a list of all watch targets in the watch list.
    public List<WatchTarget> getWatchList() {
        return new ArrayList<>(watchList);
    }
    
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        for (WatchTarget target : watchList) {
            jsonArray.put(target.toJson()); 
        }
        json.put("targets", jsonArray);
        return json;
    }
}
