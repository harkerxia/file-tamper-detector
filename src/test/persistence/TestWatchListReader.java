package persistence;

import model.WatchList;
import model.WatchTarget;
import persistence.WatchListReader;
import model.Snapshot;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

// Represents a reader test that tests WatchList from JSON data stored in file
// NOTE: This test is modeled after the JsonReaderTest class in the 
// JsonSerializationDemo provided by UBC CPSC 210.
@ExcludeFromJacocoGeneratedReport
class TestWatchListReader extends TestJson {

    @Test
    void testReaderNonExistentFile() {
        WatchListReader reader = new WatchListReader("./data/noSuchFile.json");
        try {
            WatchList wl = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyWatchList() {
        WatchListReader reader = new WatchListReader("./data/testReaderEmptyWatchList.json");
        try {
            WatchList wl = reader.read();
            assertEquals(0, wl.getWatchList().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralWatchList() {
        WatchListReader reader = new WatchListReader("./data/testReaderGeneralWatchList.json");
        try {
            WatchList wl = reader.read();
            List<WatchTarget> targets = wl.getWatchList();
            assertEquals(2, targets.size());
            
            assertEquals("./data/path1.txt", targets.get(0).getPath());
            List<Snapshot> base1 = targets.get(0).getBaseline();
            assertEquals(1, base1.size());
            checkSnapshot("./data/path1.txt", "hash1", 100L, 200L, base1.get(0));

            assertEquals("./data/path2.txt", targets.get(1).getPath());
            List<Snapshot> base2 = targets.get(1).getBaseline();
            assertEquals(2, base2.size());
            checkSnapshot("./data/path2.txt", "hash2", 300L, 400L, base2.get(0));
            checkSnapshot("./data/path2.txt", "hash3", 400L, 500L, base2.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}