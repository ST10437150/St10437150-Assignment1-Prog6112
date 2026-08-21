package hospital.test;

import hospital.service.BedManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BedManagerTest {
    private BedManager bedManager;

    @BeforeEach
    public void setUp() {
        bedManager = new BedManager();
    }

    @Test
    public void testAllocateBed() {
        assertTrue(bedManager.allocateBed("B01", "P001"));
    }

    @Test
    public void testPreventDoubleAllocation() {
        bedManager.allocateBed("B01", "P001");
        assertFalse(bedManager.allocateBed("B01", "P002"));
    }

    @Test
    public void testReleaseBed() {
        bedManager.allocateBed("B01", "P001");
        assertTrue(bedManager.releaseBed("B01"));
        assertTrue(bedManager.allocateBed("B01", "P002"));
    }

    @Test
    public void testHasAvailableBed() {
        assertTrue(bedManager.hasAvailableBed());
    }

    @Test
    public void testTotalBeds() {
        assertEquals(20, bedManager.getTotalBeds());
    }
}