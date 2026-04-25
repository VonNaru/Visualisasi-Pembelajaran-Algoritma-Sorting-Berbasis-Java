package com.sortingvisualizer.util;

/**
 * Application-wide constants
 */
public class Constants {
    private Constants() {
        // Private constructor to prevent instantiation
    }

    // Array size constants
    public static final int MIN_ARRAY_SIZE = 10;
    public static final int MAX_ARRAY_SIZE = 500;
    public static final int DEFAULT_ARRAY_SIZE = 50;

    // Animation delay constants (in milliseconds)
    public static final long MIN_DELAY_MS = 100;
    public static final long MAX_DELAY_MS = 1000;
    public static final long DEFAULT_DELAY_MS = 500;

    // Database constants
    public static final String DATABASE_NAME = "sorting_visualizer.db";

    // UI constants
    public static final int WINDOW_WIDTH = 1200;
    public static final int WINDOW_HEIGHT = 800;
    public static final String WINDOW_TITLE = "Sorting Visualizer";

    // Bar visualization constants
    public static final double MIN_BAR_HEIGHT = 5.0;
    public static final double MAX_BAR_HEIGHT = 600.0;
}
