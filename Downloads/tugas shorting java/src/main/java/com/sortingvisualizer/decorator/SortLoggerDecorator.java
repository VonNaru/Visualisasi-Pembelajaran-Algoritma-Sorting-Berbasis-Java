package com.sortingvisualizer.decorator;

import com.sortingvisualizer.algorithm.SortAlgorithm;

/**
 * Decorator Pattern Implementation
 * Wraps any SortAlgorithm to measure execution time without modifying the original algorithm
 */
public class SortLoggerDecorator implements SortAlgorithm {
    private final SortAlgorithm wrappedAlgorithm;
    private long startTime;
    private long endTime;
    private long executionTimeMs;
    private String algorithmName;

    /**
     * Constructor that wraps a sorting algorithm
     * @param wrappedAlgorithm the algorithm to wrap
     */
    public SortLoggerDecorator(SortAlgorithm wrappedAlgorithm, String algorithmName) {
        this.wrappedAlgorithm = wrappedAlgorithm;
        this.algorithmName = algorithmName;
        this.executionTimeMs = 0;
    }

    /**
     * Sorts the array while measuring execution time
     * @param array the array to sort
     */
    @Override
    public void sort(int[] array) {
        startTime = System.currentTimeMillis();
        wrappedAlgorithm.sort(array);
        endTime = System.currentTimeMillis();
        executionTimeMs = endTime - startTime;
    }

    /**
     * Returns the execution time in milliseconds
     * @return execution time in ms
     */
    public long getExecutionTimeMs() {
        return executionTimeMs;
    }

    /**
     * Returns the name of the wrapped algorithm
     * @return algorithm name
     */
    public String getAlgorithmName() {
        return algorithmName;
    }
}
