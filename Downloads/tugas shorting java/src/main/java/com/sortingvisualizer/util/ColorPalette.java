package com.sortingvisualizer.util;

import javafx.scene.paint.Color;

/**
 * Color palette for visualization
 * Defines all colors used in the UI
 */
public class ColorPalette {
    private ColorPalette() {
        // Private constructor to prevent instantiation
    }

    // Color definitions
    public static final Color NORMAL_COLOR = Color.web("#3498db");        // Blue
    public static final Color COMPARING_COLOR = Color.web("#f39c12");      // Orange/Yellow
    public static final Color SORTED_COLOR = Color.web("#2ecc71");         // Green
    public static final Color BACKGROUND_COLOR = Color.web("#ecf0f1");     // Light gray
    public static final Color TEXT_COLOR = Color.web("#2c3e50");           // Dark blue-gray
    public static final Color BUTTON_COLOR = Color.web("#3498db");         // Blue
    public static final Color BUTTON_HOVER_COLOR = Color.web("#2980b9");   // Darker blue
}
