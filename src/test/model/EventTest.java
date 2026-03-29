package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.util.Calendar;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for the Event class
 */
@ExcludeFromJacocoGeneratedReport
public class EventTest {

    private Event event;
    private Date date;

    //NOTE: these tests might fail if time at which line (2) below is executed
    //is different from time that line (1) is executed.  Lines (1) and (2) must
    //run in same millisecond for this test to make sense and pass.
    @BeforeEach
    public void runBefore() {
        event = new Event("Sensor open at door");   // (1)
        date = Calendar.getInstance().getTime();   // (2)
    }

    @Test
    public void testEvent() {
        assertEquals("Sensor open at door", event.getDescription());
        assertTrue(Math.abs(date.getTime() - event.getDate().getTime()) < 50);
    }

    @Test
    public void testToString() {
        assertEquals(date.toString() + "\n" + "Sensor open at door", event.toString());
    }

    @Test
    public void testEquals() {
        assertFalse(event.equals(null));
        assertFalse(event.equals("This is a string, not an Event"));
        assertTrue(event.equals(event));

        Event e2 = new Event("A different event");
        assertFalse(event.equals(e2));
    }

    @Test
    public void testHashCode() {
        int expectedHash = 13 * event.getDate().hashCode() + event.getDescription().hashCode();
        assertEquals(expectedHash, event.hashCode());
    }
}
