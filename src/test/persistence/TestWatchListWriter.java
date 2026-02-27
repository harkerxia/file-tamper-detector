package persistence;

import model.WatchList;
import model.WatchTarget;
import model.Snapshot;

import org.junit.jupiter.api.Test;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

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
            assertEquals(0, watchList.getWatchTargets().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralWatchList() {
        try {
            WatchList watchList = new WatchList();
            
            WatchTarget watchTargetA = new WatchTarget("./data/fake1.txt", true);
            watchTargetA.addRestoredSnapshot(new Snapshot("./data/fake1.txt", "hash1", 100L, 200L));
            
            WatchTarget watchTargetB = new WatchTarget("./data/fake2.txt", true);
            watchTargetB.addRestoredSnapshot(new Snapshot("./data/fake2.txt", "hash2", 300L, 400L));
            watchTargetB.addRestoredSnapshot(new Snapshot("./data/fake2.txt", "hash3", 400L, 500L));
            
            watchList.addWatchTarget(watchTargetA);
            watchList.addWatchTarget(watchTargetB);

            WatchListWriter writer = new WatchListWriter("./data/testWriterGeneralWatchList.json");
            writer.open();
            writer.write(watchList);
            writer.close();

            WatchListReader reader = new WatchListReader("./data/testWriterGeneralWatchList.json");
            watchList = reader.read();
            List<WatchTarget> targets = watchList.getWatchList();
            
            assertEquals(2, targets.size());
            
            assertEquals("./data/fake1.txt", targets.get(0).getPath());
            List<Snapshot> base1 = targets.get(0).getBaseline();
            assertEquals(1, base1.size());
            checkSnapshot("./data/fake1.txt", "hash1", 100L, 200L, base1.get(0));

            assertEquals("./data/fake2.txt", targets.get(1).getPath());
            List<Snapshot> base2 = targets.get(1).getBaseline();
            assertEquals(2, base2.size());
            checkSnapshot("./data/fake2.txt", "hash2", 300L, 400L, base2.get(0));
            checkSnapshot("./data/fake2.txt", "hash3", 400L, 500L, base2.get(1));
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}