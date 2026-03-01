package model;

import java.io.File;
import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

import java.io.PrintWriter;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class TestWatchTarget {
    private WatchTarget watchTargetA;
    private WatchTarget watchTargetB;
    private String filePathA = "file1.txt";
    private String filePathB = "file2.txt";
    private String filePathC = "file3.txt";

    @BeforeEach
    void runBefore() throws Exception {
        createFile(filePathA, "Original Content 114514");
        createFile(filePathB, "Original Content 1919810");
        watchTargetA = new WatchTarget(filePathA);
        watchTargetB = new WatchTarget(filePathB);
    }

    @Test
    void testConstructor() throws Exception {
        assertFalse(watchTargetA.getBaseline().isEmpty());
        assertEquals(1, watchTargetA.getBaseline().size());
        assertEquals(filePathA, watchTargetA.getBaseline().get(0).getPath());

        assertFalse(watchTargetB.getBaseline().isEmpty());
        assertEquals(1, watchTargetB.getBaseline().size());
        assertEquals(filePathB, watchTargetB.getBaseline().get(0).getPath());
        
        assertThrows(java.io.IOException.class, () -> {
            new WatchTarget(filePathC);
        });
    }

    @Test
    void testGetPath() throws Exception {
        assertEquals(filePathA, watchTargetA.getPath());
        assertEquals(filePathB, watchTargetB.getPath());
    }

    @Test
    void testGetBaseline() throws Exception {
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
    void testSnapshotUpdatesHash() throws Exception {
        Snapshot firstSnapshot = watchTargetA.getBaseline().get(0);
        assertNotNull(firstSnapshot.getHash());

        Snapshot secondSnapshot = watchTargetA.takeSnapshot();
        assertEquals(firstSnapshot.getHash(), secondSnapshot.getHash());
        createFile(filePathA, "Modified Content");

        Snapshot thirdSnapshot = watchTargetA.takeSnapshot();
        assertNotEquals(secondSnapshot.getHash(), thirdSnapshot.getHash());
    }

    @Test
    void testSnapshotUpdatesTimestamp() throws Exception {
        long before = watchTargetA.getBaseline().get(0).getLastModified();
        Thread.sleep(100);
        createFile(filePathA, "Modified Content");
        Snapshot snapshot = watchTargetA.takeSnapshot();
        long after = snapshot.getLastModified();
        assertTrue(after > before);
    }

    @Test
    void testTakeSnapshot() throws Exception {
        Snapshot snapshotA = watchTargetA.takeSnapshot();
        assertEquals(snapshotA, watchTargetA.getBaseline().get(1));
        Snapshot snapshotB = watchTargetB.takeSnapshot();
        assertEquals(snapshotB, watchTargetB.getBaseline().get(1));
        Snapshot snapshotC = watchTargetA.takeSnapshot();
        assertEquals(snapshotC, watchTargetA.getBaseline().get(2));
    }

    @Test
    void testCheckIntegrity() throws Exception {
        assertTrue(watchTargetA.checkIntegrity().isEmpty());
        watchTargetA.takeSnapshot();
        Thread.sleep(100);
        createFile(filePathA, "Modified Content");
        List<String> report = watchTargetA.checkIntegrity();
        String message = report.get(0);
        assertTrue(message.contains("Modified between"));
        deleteDirectory(new File(filePathA));
        report = watchTargetA.checkIntegrity();
        assertTrue(report.get(1).contains("Deleted after"));
    }

    @Test
    void testEmptyDirectory() throws Exception {
        String emptyPath = "null";
        new File(emptyPath).mkdir();
        WatchTarget emptyTarget = new WatchTarget(emptyPath);
        assertNotNull(emptyTarget.getBaseline().get(0).getHash());
        assertTrue(emptyTarget.checkIntegrity().isEmpty());
        deleteDirectory(new File(emptyPath));
    }

    @Test
    void testDirectoryHashAndIntegrity() throws Exception {
        String path = "test114514";
        String subPath = path + File.separator + "1919810";
        
        new File(path).mkdir();
        new File(subPath).mkdir();
        
        createFile(path + File.separator + "114514.txt", "hnhnhn...");
        createFile(subPath + File.separator + "1919810.txt", "aaaaaaaaa!!!");

        WatchTarget dirTarget = new WatchTarget(path);
        assertTrue(dirTarget.checkIntegrity().isEmpty());

        createFile(subPath + File.separator + "1919810.txt", "1145141919810");
        assertFalse(dirTarget.checkIntegrity().isEmpty());
        assertTrue(dirTarget.checkIntegrity().get(0).contains("Modified between"));

        deleteDirectory(new File(path));
    }

    /* PRIVATE HELPER METHODS */

    private void createFile(String path, String content) throws Exception{
        PrintWriter writer = new PrintWriter(path, "UTF-8");
        writer.print(content);
        writer.close();
    }

    private void deleteDirectory(File directory) {
        if (directory.exists()) {
            File[] files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isDirectory()) {
                        deleteDirectory(file);
                    } else {
                        file.delete();
                    }
                }
            }
            directory.delete();
        }
    }

    @AfterEach
    void cleanup() {
        deleteDirectory(new File(filePathA));
        deleteDirectory(new File(filePathB));
        deleteDirectory(new File("test114514"));
        deleteDirectory(new File("null"));
    }
}
