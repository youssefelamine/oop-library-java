package com.example.ooplibrary.utils;

/**
 * Tiny utility class to demonstrate a static helper and reuse.
 */
public final class MathUtils {
    private MathUtils() {}

    public static double clamp(double value, double min, double max) {
        if (Double.isNaN(value)) return min;
        if (value < min) return min;
        if (value > max) return max;
        return value;
    }
}
