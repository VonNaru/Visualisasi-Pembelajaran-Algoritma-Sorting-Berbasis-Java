package com.sortingvisualizer.factory;

import com.sortingvisualizer.algorithm.*;

/**
 * Factory Pattern Implementation
 * Creates sorting algorithm instances based on type
 * Eliminates tight coupling between UI and algorithm classes
 */
public class SortFactory {

    private SortFactory() {
        // Private constructor to prevent instantiation
    }

    /**
     * Creates a sorting algorithm instance based on the specified type
     * @param type the algorithm type
     * @param delayTime delay between operations in milliseconds
     * @param callback callback for UI notifications
     * @return a SortAlgorithm instance
     * @throws IllegalArgumentException if type is unknown
     */
    public static SortAlgorithm createSorter(AlgorithmType type, long delayTime, SwapCallback callback) {
        if (type == null) {
            throw new IllegalArgumentException("Algorithm type cannot be null");
        }

        return switch (type) {
            case BUBBLE_SORT -> new BubbleSort(delayTime, callback);
            case SELECTION_SORT -> new SelectionSort(delayTime, callback);
            case QUICK_SORT -> new QuickSort(delayTime, callback);
        };
    }

    /**
     * Overloaded method with default delay time
     * @param type the algorithm type
     * @param callback callback for UI notifications
     * @return a SortAlgorithm instance
     */
    public static SortAlgorithm createSorter(AlgorithmType type, SwapCallback callback) {
        return createSorter(type, 500, callback);
    }
}
