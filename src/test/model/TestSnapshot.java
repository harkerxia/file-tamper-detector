package model;

import java.util.Date;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class TestSnapshot {
    private Snapshot snapshotA;
    private Snapshot snapshotB;
    private long timestamp;

    @BeforeEach
    void runBefore() {
        timestamp = System.currentTimeMillis();
        snapshotA = new Snapshot("file1.txt", "hash1", timestamp);
        snapshotB = new Snapshot("file2.txt", "hash2", timestamp + 1000);
    }

    @Test
    void testConstructor() {
        assertNotNull(snapshotA);
        assertNotNull(snapshotB);
    }
    
    @Test
    void testGetFilePath() {
        assertEquals("file1.txt", snapshotA.getPath());
        assertEquals("file2.txt", snapshotB.getPath());
    }

    @Test   
    void testGetHash() {
        assertEquals("hash1", snapshotA.getHash());
        assertEquals("hash2", snapshotB.getHash());
    }

    @Test
    void testGetLastModified() {
        assertEquals(timestamp, snapshotA.getLastModified());
        assertEquals(timestamp + 1000, snapshotB.getLastModified());
    }

    @Test
    void testGetCreateTime() {
        long before = System.currentTimeMillis();
        snapshotA = new Snapshot("file1.txt", "hash1", timestamp);
        snapshotB = new Snapshot("file2.txt", "hash2", timestamp + 1000);
        
        long after = System.currentTimeMillis();
        assertTrue(snapshotA.getCreateTime() >= before && snapshotA.getCreateTime() <= after);
        assertTrue(snapshotB.getCreateTime() >= before && snapshotB.getCreateTime() <= after);
    }

    @Test
    void testGetReadableLastModified() {
        assertEquals(new Date(timestamp).toString(), snapshotA.getReadableLastModified());
        assertEquals(new Date(timestamp + 1000).toString(), snapshotB.getReadableLastModified());
    }

    @Test
    void testToString() {
        assertTrue(snapshotA.toString().contains("file1.txt"));
        assertTrue(snapshotA.toString().contains("hash1"));
        assertTrue(snapshotA.toString().contains("time="));
        assertEquals("Snapshot{path=\"file1.txt\", hash=\"hash1\", time=" + timestamp + "}", snapshotA.toString());
    }
}
