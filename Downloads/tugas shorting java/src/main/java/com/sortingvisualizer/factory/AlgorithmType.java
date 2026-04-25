package com.sortingvisualizer.factory;

/**
 * Enum representing available sorting algorithms
 */
public enum AlgorithmType {
    BUBBLE_SORT("Bubble Sort"),
    SELECTION_SORT("Selection Sort"),
    QUICK_SORT("Quick Sort");

    private final String displayName;

    AlgorithmType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
