package persistence;

import model.WatchList;
import model.WatchTarget;
import model.Snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// NOTE: This class is modeled after the JsonTest class in the 
// JsonSerializationDemo provided by UBC CPSC 210.
@ExcludeFromJacocoGeneratedReport
public class TestJson {
    protected void checkSnapshot(String path, String hash, 
                                 long lastModified, long createTime, 
                                 Snapshot snapshot) {
        assertEquals(path, snapshot.getPath());
        assertEquals(hash, snapshot.getHash());
        assertEquals(lastModified, snapshot.getLastModified());
        assertEquals(createTime, snapshot.getCreateTime());
    }
}
