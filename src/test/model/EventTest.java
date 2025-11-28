package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the Event class
 */
public class EventTest {
    private Event e1;
    private Event e2;
    private Date d1;
    private Date d2;

    // NOTE: these tests might fail if time at which line (2) below is executed
    // is different from time that line (1) is executed. Lines (1) and (2) must
    // run in same millisecond for this test to make sense and pass.

    @BeforeEach
    public void runBefore() {

        e1 = new Event("Added AcademicSession");
        d1 = Calendar.getInstance().getTime();
        List<String> timeWasteList = new ArrayList<>();
        for (int i = 0; i < 1000000; i++) {
            String timeWaste = "abcdefghiJKlimo " + i + "lalalala";
            timeWasteList.add(timeWaste);
            // used to create a time difference between the two events e1 and e2
        }
        e2 = new Event("Removed Course");
        d2 = Calendar.getInstance().getTime();
    }

    @Test
    public void testEvent() {
        assertEquals("Added AcademicSession", e1.getDescription());
        assertTrue(closeEnoughHelper(d1, e1.getDate(), 0));
        assertFalse(closeEnoughHelper(d1, e1.getDate(), 100));
        assertEquals("Removed Course", e2.getDescription());
        assertTrue(closeEnoughHelper(d2, e2.getDate(), 0));
        assertFalse(closeEnoughHelper(d2, e2.getDate(), 100));
        assertFalse(closeEnoughHelper(d2, e1.getDate(), 0));
        assertFalse(closeEnoughHelper(d1, e2.getDate(), 0));
    }

    // EFFECTS: returns true if two dates are close enough to be the same date approximately,
    // returns false if they are not within 10ms of eachother
    public boolean closeEnoughHelper(Date d1, Date d2, int add) {
        long time1 = d1.getTime();
        long time2 = d2.getTime();
        if (((time1 + 10) > time2) && (time2 > (time1 - 10 + add))) {
            return true;
        } else {
            return false;
        }
    }

    @Test
    public void testToString() {
        assertEquals(d1.toString() + "\n" + "Added AcademicSession", e1.toString());
    }

    @Test
    public void testHashCode() {
        int testHashCode = (13 * e1.getDate().hashCode() + e1.getDescription().hashCode());
        assertEquals(testHashCode, e1.hashCode());
        assertFalse(testHashCode + 1 == e1.hashCode());
    }

    @Test
    public void testEqualsForEvent() {
        int i = 0;
        assertFalse(e1.equals(null));
        assertFalse(e1.equals(i));
        assertTrue(e1.equals(e1));
        assertFalse(e2.equals(null));
        assertFalse(e2.equals(i));
        assertTrue(e2.equals(e2));
        assertFalse(e1.equals(e2));
    }
}
