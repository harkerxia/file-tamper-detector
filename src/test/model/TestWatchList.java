package model;

import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.PrintWriter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class TestWatchList {
    private WatchList watchList;
    private WatchTarget watchTargetA;
    private WatchTarget watchTargetB;

    @BeforeEach
    void runBefore() throws Exception {
        watchList = new WatchList();
        createFile("file1.txt", "114514");
        createFile("file2.txt", "1919810");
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
        assertEquals(1, watchList.getWatchList().size());

        watchList.addWatchTarget(watchTargetB);
        assertTrue(watchList.getWatchList().contains(watchTargetB));
        assertEquals(2, watchList.getWatchList().size());

        watchList.addWatchTarget(watchTargetA);
        assertEquals(2, watchList.getWatchList().size());
    }
    
    @Test
    void testRemoveWatchTarget() throws Exception {
        watchList.addWatchTarget(watchTargetA);
        watchList.addWatchTarget(watchTargetB);
        
        assertTrue(watchList.getWatchList().contains(watchTargetA));
        assertTrue(watchList.getWatchList().contains(watchTargetB));
        assertEquals(2, watchList.getWatchList().size());

        watchList.removeWatchTarget(watchTargetA);
        assertFalse(watchList.getWatchList().contains(watchTargetA));
        assertTrue(watchList.getWatchList().contains(watchTargetB));
        assertEquals(1, watchList.getWatchList().size());

        watchList.removeWatchTarget(watchTargetB);
        assertFalse(watchList.getWatchList().contains(watchTargetB));
        assertEquals(0, watchList.getWatchList().size());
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

    /* PRIVATE HELPER METHODS */
    private void createFile(String path, String content) throws Exception {
        PrintWriter writer = new PrintWriter(path, "UTF-8");
        writer.print(content);
        writer.close();
    }
}
