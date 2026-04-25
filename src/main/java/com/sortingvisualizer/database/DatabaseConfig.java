package com.sortingvisualizer.database;

/**
 * Database configuration constants
 */
public class DatabaseConfig {
    private DatabaseConfig() {
        // Private constructor to prevent instantiation
    }

    public static final String DATABASE_NAME = "sorting_visualizer.db";
    public static final String DATABASE_PATH = System.getProperty("user.home") + "/SortingVisualizer/";
    public static final String DATABASE_URL = "jdbc:sqlite:" + DATABASE_PATH + DATABASE_NAME;
    
    public static final String TABLE_NAME = "simulation_history";
}
