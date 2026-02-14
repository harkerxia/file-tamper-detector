package model;

import java.io.File;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestWatchTarget {
    private WatchTarget watchTarget;

    @BeforeEach
    void runBefore() {
        watchTarget = new WatchTarget("file1.txt");
    }

    @Test
    void testConstructor() {
        assertEquals("file1.txt", watchTarget.getPath());
        assertTrue(watchTarget.getBaseline().isEmpty());
    }

    @Test
    void testGetPath() {
        assertEquals("file1.txt", watchTarget.getPath());
    }

    @Test
    void testGetBaseline() {
        Snapshot snapshotA = watchTarget.takeSnapshot();
        Snapshot snapshotB = watchTarget.takeSnapshot();
        assertFalse(watchTarget.getBaseline().isEmpty());
        assertEquals(snapshotA, watchTarget.getBaseline().get(0));
        assertEquals(snapshotB, watchTarget.getBaseline().get(1));
        assertEquals(2, watchTarget.getBaseline().size());
    }

    @Test
    void testTakeSnapshot() {
        Snapshot snapshotA = watchTarget.takeSnapshot();
        assertEquals(snapshotA, watchTarget.getBaseline().get(0));
        Snapshot snapshotB = watchTarget.takeSnapshot();
        assertEquals(snapshotB, watchTarget.getBaseline().get(1));
    }

    @Test
    void testCheckIntegrity() {
        // This test is a placeholder since the actual integrity check logic is not implemented.
        // In a complete implementation, we would set up a test file, take a snapshot, modify the file,
        // and then check that the integrity report correctly identifies the change.
        assertTrue(watchTarget.checkIntegrity().isEmpty());
    }
}
