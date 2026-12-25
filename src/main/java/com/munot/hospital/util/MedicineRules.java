package com.munot.hospital.util;

/** How a saved medicine's remembered values (composition, dosage, frequency, duration, instructions) are updated. */
public final class MedicineRules {
    private MedicineRules() {}

    /** Trims; blank becomes null; cut to the column length. */
    public static String clean(String v, int max) {
        if (v == null) return null;
        String t = v.trim();
        if (t.isEmpty()) return null;
        return t.length() > max ? t.substring(0, max) : t;
    }

    /**
     * Value to store after a prescription is saved.
     * snapshot=false (draft / edit): a blank field never erases what is remembered, so half-typed rows are harmless.
     * snapshot=true (consultation completed): the final prescription is exactly what is remembered, blank clears it.
     */
    public static String merge(String current, String incoming, boolean snapshot, int max) {
        String v = clean(incoming, max);
        return (snapshot || v != null) ? v : current;
    }
}