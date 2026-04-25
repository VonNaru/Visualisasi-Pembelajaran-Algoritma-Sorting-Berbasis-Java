package com.sortingvisualizer.algorithm;

/**
 * Strategy Pattern Interface
 * Defines contract for all sorting algorithms
 */
@FunctionalInterface
public interface SortAlgorithm {
    /**
     * Sorts the given array
     * @param array the array to sort
     */
    void sort(int[] array);
}
