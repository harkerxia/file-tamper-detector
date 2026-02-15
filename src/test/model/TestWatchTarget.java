package model;

import java.io.File;
import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

import java.io.PrintWriter;
import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

public class TestWatchTarget {
    private WatchTarget watchTargetA;
    private WatchTarget watchTargetB;
    private String filePathA = "file1.txt";
    private String filePathB = "file2.txt";

    @BeforeEach
    void runBefore() {
        createFile(filePathA, "Original Content 114514");
        createFile(filePathB, "Original Content 1919810");
        watchTargetA = new WatchTarget(filePathA);
        watchTargetB = new WatchTarget(filePathB);
    }

    @Test
    void testConstructor() {
        assertFalse(watchTargetA.getBaseline().isEmpty());
        assertEquals(1, watchTargetA.getBaseline().size());
        assertEquals(filePathA, watchTargetA.getBaseline().get(0).getPath());
        assertFalse(watchTargetB.getBaseline().isEmpty());
        assertEquals(1, watchTargetB.getBaseline().size());
        assertEquals(filePathB, watchTargetB.getBaseline().get(0).getPath());
    }

    @Test
    void testGetPath() {
        assertEquals(filePathA, watchTargetA.getPath());
        assertEquals(filePathB, watchTargetB.getPath());
    }

    @Test
    void testGetBaseline() {
        assertEquals(1, watchTargetA.getBaseline().size());
        assertEquals(1, watchTargetB.getBaseline().size());

        Snapshot snapshotA = watchTargetA.takeSnapshot();
        Snapshot snapshotB = watchTargetB.takeSnapshot();
        assertFalse(watchTargetA.getBaseline().isEmpty());
        assertFalse(watchTargetB.getBaseline().isEmpty());
        assertEquals(2, watchTargetA.getBaseline().size());
        assertEquals(2, watchTargetB.getBaseline().size());
        assertEquals(snapshotA, watchTargetA.getBaseline().get(1));
        assertEquals(snapshotB, watchTargetB.getBaseline().get(1));

        Snapshot snapshotC = watchTargetA.takeSnapshot();
        assertEquals(3, watchTargetA.getBaseline().size());
        assertEquals(snapshotC, watchTargetA.getBaseline().get(2));
    }

    @Test
    void testSnapshotUpdatesHash() {
        Snapshot firstSnapshot = watchTargetA.getBaseline().get(0);
        assertNotNull(firstSnapshot.getHash());

        Snapshot secondSnapshot = watchTargetA.takeSnapshot();
        assertEquals(firstSnapshot.getHash(), secondSnapshot.getHash());
        createFile(filePathA, "Modified Content");

        Snapshot thirdSnapshot = watchTargetA.takeSnapshot();
        assertNotEquals(secondSnapshot.getHash(), thirdSnapshot.getHash());
    }

    @Test
    void testSnapshotUpdatesTimestamp() throws InterruptedException {
        long before = watchTargetA.getBaseline().get(0).getLastModified();
        Thread.sleep(100);
        createFile(filePathA, "Modified Content");

        Snapshot snapshot = watchTargetA.takeSnapshot();
        long after = snapshot.getLastModified();
        assertTrue(after > before);
    }

    @Test
    void testTakeSnapshot() {
        Snapshot snapshotA = watchTargetA.takeSnapshot();
        assertEquals(snapshotA, watchTargetA.getBaseline().get(1));
        Snapshot snapshotB = watchTargetB.takeSnapshot();
        assertEquals(snapshotB, watchTargetB.getBaseline().get(1));
        Snapshot snapshotC = watchTargetA.takeSnapshot();
        assertEquals(snapshotC, watchTargetA.getBaseline().get(2));
    }

    @Test
    void testCheckIntegrity() throws InterruptedException {
        assertTrue(watchTargetA.checkIntegrity().isEmpty());
        watchTargetA.takeSnapshot();
        Thread.sleep(100);
        createFile(filePathA, "Modified Content");
        List<String> report = watchTargetA.checkIntegrity();
        assertFalse(report.isEmpty());
    }

    private void createFile(String path, String content) {
        try (PrintWriter writer = new PrintWriter(path, "UTF-8")) {
            writer.print(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @AfterEach
    private void cleanup() {
        File fA = new File(filePathA);
        if (fA.exists()) {
            fA.delete();
        }
        File fB = new File(filePathB);
        if (fB.exists()) {
            fB.delete();
        }
    }
}
