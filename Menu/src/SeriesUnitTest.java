import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SeriesUnitTest {

    private Series seriesManager;

    @BeforeEach
    void setUp() {
        seriesManager = new Series();
        // Add a sample series for testing
        seriesManager.addSeriesForTest("S001", "My Series", "12", "10");
    }

    // 1. Test searching for a series that exists
    @Test
    void testSearchSeriesFound() {
        SeriesModel s = seriesManager.getSeriesById("S001");
        assertNotNull(s, "Series should be found");
        assertEquals("My Series", s.getSeriesName());
        assertEquals("12", s.getSeriesAge());
    }

    // 2. Test searching for a series that does NOT exist
    @Test
    void testSearchSeriesNotFound() {
        SeriesModel s = seriesManager.getSeriesById("S999");
        assertNull(s, "Series should not be found");
    }

    // 3. Test updating series age
    @Test
    void testUpdateSeries() {
        boolean updated = seriesManager.updateSeriesAgeForTest("S001", "15");
        SeriesModel s = seriesManager.getSeriesById("S001");
        assertTrue(updated, "Series should be updated");
        assertEquals("15", s.getSeriesAge());
    }

    // 4. Test deleting a series
    @Test
    void testDeleteSeries() {
        boolean deleted = seriesManager.deleteSeriesForTest("S001");
        SeriesModel s = seriesManager.getSeriesById("S001");
        assertTrue(deleted, "Series should be deleted");
        assertNull(s, "Series should no longer exist");
    }

    // 5. Test deleting a series that does not exist
    @Test
    void testDeleteSeriesNotFound() {
        boolean deleted = seriesManager.deleteSeriesForTest("S999");
        assertFalse(deleted, "Non-existing series should not be deleted");
    }

    // 6. Test valid age restrictions
    @Test
    void testSeriesAgeValid() {
        assertTrue(seriesManager.isValidAge("2"), "Age 2 should be valid");
        assertTrue(seriesManager.isValidAge("12"), "Age 12 should be valid");
        assertTrue(seriesManager.isValidAge("18"), "Age 18 should be valid");
    }

    // 7. Test invalid age restrictions
    @Test
    void testSeriesAgeInvalid() {
        assertFalse(seriesManager.isValidAge("1"), "Age 1 should be invalid");
        assertFalse(seriesManager.isValidAge("19"), "Age 19 should be invalid");
        assertFalse(seriesManager.isValidAge("abc"), "Non-numeric age should be invalid");
    }
}
