package model;

import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestWatchList {
    private WatchList watchList;
    private WatchTarget watchTargetA;
    private WatchTarget watchTargetB;

    @BeforeEach
    void runBefore() {
        watchList = new WatchList();
        watchTargetA = new WatchTarget("file1.txt", "hash1");
        watchTargetB = new WatchTarget("file2.txt", "hash2");
    }

    @Test
    void testConstructor() {
        assertTrue(watchList.getWatchList().isEmpty());
    }
    
    @Test
    void testAddWatchTarget() {
        assertFalse(watchList.getWatchList().contains(watchTargetA));
        assertFalse(watchList.getWatchList().contains(watchTargetB));

        watchList.addWatchTarget(watchTargetA);
        assertTrue(watchList.getWatchList().contains(watchTargetA));
        assertFalse(watchList.getWatchList().contains(watchTargetB));
        watchList.addWatchTarget(watchTargetB);
        assertTrue(watchList.getWatchList().contains(watchTargetB));
    }
    
    @Test
    void testRemoveWatchTarget() {
        watchList.addWatchTarget(watchTargetA);
        watchList.addWatchTarget(watchTargetB);
        assertTrue(watchList.getWatchList().contains(watchTargetA));
        assertTrue(watchList.getWatchList().contains(watchTargetB));

        watchList.removeWatchTarget(watchTargetA);
        assertFalse(watchList.getWatchList().contains(watchTargetA));
        assertTrue(watchList.getWatchList().contains(watchTargetB));
        watchList.removeWatchTarget(watchTargetB);
        assertFalse(watchList.getWatchList().contains(watchTargetB));
    }

    @Test
    void testGetWatchList() {
        List<WatchTarget> watchTargets = new ArrayList<>();
        watchList.addWatchTarget(watchTargetA);
        watchTargets.add(watchTargetA);
        assertEquals(watchTargets, watchList.getWatchList());
        watchList.addWatchTarget(watchTargetB);
        watchTargets.add(watchTargetB);
        assertEquals(watchTargets, watchList.getWatchList());
    }
}
