package programmingassignment1;

import org.junit.*;
import static org.junit.Assert.*;

public class SeriesTest {
    private Series manager;

    @Before
    public void setUp() {
        manager = new Series();
        // Preload a series for testing
        manager.seriesList.add(new ProgrammingAssignment1("S1", "Breaking Code", 16, 10));
    }

    // ------------------- SEARCH TESTS -------------------
    @Test
    public void TestSearchSeries() {
        ProgrammingAssignment1 result = manager.searchSeries("S1");
        assertNotNull("Series should be found", result);
        assertEquals("Breaking Code", result.seriesName);
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        ProgrammingAssignment1 result = manager.searchSeries("S999");
        assertNull("Series should not be found", result);
    }

    // ------------------- UPDATE TEST -------------------
    @Test
    public void TestUpdateSeries() {
        ProgrammingAssignment1 s = manager.searchSeries("S1");
        s.seriesName = "Updated Code";
        s.seriesAge = 10;
        s.seriesNumberOfEpisodes = 20;

        assertEquals("Updated Code", s.seriesName);
        assertEquals(10, s.seriesAge);
        assertEquals(20, s.seriesNumberOfEpisodes);
    }

    // ------------------- DELETE TESTS -------------------
    @Test
    public void TestDeleteSeries() {
        ProgrammingAssignment1 s = manager.searchSeries("S1");
        manager.seriesList.remove(s);

        ProgrammingAssignment1 deleted = manager.searchSeries("S1");
        assertNull("Series should be deleted", deleted);
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        int initialSize = manager.seriesList.size();
        ProgrammingAssignment1 s = manager.searchSeries("S999");
        if (s != null) {
            manager.seriesList.remove(s);
        }
        assertEquals("List size should remain unchanged", initialSize, manager.seriesList.size());
    }

    // ------------------- AGE RESTRICTION TESTS -------------------
    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        assertTrue("Age 10 should be valid", manager.isValidAge(10));
        assertTrue("Age 2 should be valid", manager.isValidAge(2));
        assertTrue("Age 18 should be valid", manager.isValidAge(18));
    }

    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        assertFalse("Age 1 should be invalid", manager.isValidAge(1));
        assertFalse("Age 19 should be invalid", manager.isValidAge(19));
        assertFalse("Negative age should be invalid", manager.isValidAge(-5));
    }
}
