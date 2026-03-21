package persistence;

import model.WatchList;
import model.WatchTarget;
import model.Snapshot;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// Represents a writer test that tests WatchList from JSON data stored in file
// NOTE: This test is modeled after the JsonWriterTest class in the 
// JsonSerializationDemo provided by UBC CPSC 210.
@ExcludeFromJacocoGeneratedReport
class TestWatchListWriter extends TestJson {
    @Test
    void testWriterInvalidFile() {
        try {
            WatchListWriter writer = new WatchListWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyWatchList() {
        try {
            WatchList watchList = new WatchList();
            WatchListWriter writer = new WatchListWriter("./data/testWriterEmptyWatchList.json");
            writer.open();
            writer.write(watchList);
            writer.close();

            WatchListReader reader = new WatchListReader("./data/testWriterEmptyWatchList.json");
            watchList = reader.read();
            assertEquals(0, watchList.getWatchList().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralWatchList() {
        try {
            WatchList watchList = createGeneralWatchList();

            WatchListWriter writer = new WatchListWriter("./data/testWriterGeneralWatchList.json");
            writer.open();
            writer.write(watchList);
            writer.close();

            WatchListReader reader = new WatchListReader("./data/testWriterGeneralWatchList.json");
            List<WatchTarget> targets = reader.read().getWatchList();
            
            assertEquals(2, targets.size());
            
            assertEquals("./data/fake1.txt", targets.get(0).getPath());
            assertEquals(1, targets.get(0).getBaseline().size());
            
            assertEquals("./data/fake2.txt", targets.get(1).getPath());
            assertEquals(2, targets.get(1).getBaseline().size());
            
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    private WatchList createGeneralWatchList() {
        WatchList watchList = new WatchList();
        
        WatchTarget targetA = new WatchTarget("./data/fake1.txt", true);
        targetA.addRestoredSnapshot(new Snapshot("./data/fake1.txt", "hash1", 100L, 200L));
        watchList.addWatchTarget(targetA);
        
        WatchTarget targetB = new WatchTarget("./data/fake2.txt", true);
        targetB.addRestoredSnapshot(new Snapshot("./data/fake2.txt", "hash2", 300L, 400L));
        targetB.addRestoredSnapshot(new Snapshot("./data/fake2.txt", "hash3", 400L, 500L));
        watchList.addWatchTarget(targetB);
        
        return watchList;
    }
}
