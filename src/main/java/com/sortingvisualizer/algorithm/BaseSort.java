package com.sortingvisualizer.algorithm;

/**
 * Abstract base class for sorting algorithms
 * Implements common functionality and enforces structure for all sorting algorithms
 */
public abstract class BaseSort implements SortAlgorithm {
    protected int[] array;
    protected long delayTime;
    protected SwapCallback callback;

    /**
     * Constructor for BaseSort
     * @param delayTime delay between operations in milliseconds
     * @param callback callback for UI notifications
     */
    public BaseSort(long delayTime, SwapCallback callback) {
        this.delayTime = delayTime;
        this.callback = callback;
    }

    /**
     * Swaps two elements in the array
     * @param i first index
     * @param j second index
     */
    protected void swap(int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    /**
     * Notifies UI about swap or comparison
     * Also handles delay for visualization
     * @param i first index
     * @param j second index
     * @param isComparing true if comparing, false if swapping
     */
    protected void notifySwap(int i, int j, boolean isComparing) {
        if (callback != null) {
            callback.onSwap(i, j, isComparing);
        }
        try {
            Thread.sleep(delayTime);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Abstract sort method to be implemented by subclasses
     * @param array the array to sort
     */
    @Override
    public abstract void sort(int[] array);
}
