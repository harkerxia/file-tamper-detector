package model;

import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestWatchList {
    private WatchList watchList;
    private WatchTarget watchTargetA;
    private WatchTarget watchTargetB;

    @BeforeEach
    void runBefore() throws Exception {
        watchList = new WatchList();
        watchTargetA = new WatchTarget("file1.txt");
        watchTargetB = new WatchTarget("file2.txt");
    }

    @Test
    void testConstructor() throws Exception {
        assertTrue(watchList.getWatchList().isEmpty());
    }
    
    @Test
    void testAddWatchTarget() throws Exception {
        assertFalse(watchList.getWatchList().contains(watchTargetA));
        assertFalse(watchList.getWatchList().contains(watchTargetB));

        watchList.addWatchTarget(watchTargetA);
        assertTrue(watchList.getWatchList().contains(watchTargetA));
        assertFalse(watchList.getWatchList().contains(watchTargetB));
        watchList.addWatchTarget(watchTargetB);
        assertTrue(watchList.getWatchList().contains(watchTargetB));
    }
    
    @Test
    void testRemoveWatchTarget() throws Exception {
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
    void testGetWatchList() throws Exception {
        List<WatchTarget> watchTargets = new ArrayList<>();
        watchList.addWatchTarget(watchTargetA);
        watchTargets.add(watchTargetA);
        assertEquals(watchTargets, watchList.getWatchList());
        watchList.addWatchTarget(watchTargetB);
        watchTargets.add(watchTargetB);
        assertEquals(watchTargets, watchList.getWatchList());
    }
}
