package com.munot.hospital.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MedicineRulesTest {
    @Test
    void cleanTrimsBlanksToNullAndCuts() {
        assertEquals("1 tablet", MedicineRules.clean("  1 tablet ", 100));
        assertNull(MedicineRules.clean("   ", 100));
        assertNull(MedicineRules.clean(null, 100));
        assertEquals("abc", MedicineRules.clean("abcdef", 3));
    }

    @Test
    void draftSaveOverwritesWithNewValue() {
        assertEquals("7 days", MedicineRules.merge("5 days", "7 days", false, 100));
    }

    @Test
    void draftSaveNeverErasesWithBlank() {
        assertEquals("5 days", MedicineRules.merge("5 days", "", false, 100));
        assertEquals("5 days", MedicineRules.merge("5 days", null, false, 100));
        assertEquals("5 days", MedicineRules.merge("5 days", "  ", false, 100));
    }

    @Test
    void completedSaveStoresFinalLineExactlyIncludingBlank() {
        assertEquals("10 days", MedicineRules.merge("5 days", "10 days", true, 100));
        assertNull(MedicineRules.merge("after food", "", true, 300));
        assertNull(MedicineRules.merge("after food", null, true, 300));
    }

    @Test
    void firstTimeMedicineStartsEmptyAndTakesValues() {
        assertEquals("1", MedicineRules.merge(null, "1", false, 100));
        assertNull(MedicineRules.merge(null, "", false, 100));
    }
}