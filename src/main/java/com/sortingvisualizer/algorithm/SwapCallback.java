package com.sortingvisualizer.algorithm;

/**
 * Functional Interface for swap notifications
 * Used to notify UI when array elements are swapped or compared
 */
@FunctionalInterface
public interface SwapCallback {
    /**
     * Called when a swap or comparison occurs
     * @param index1 first index
     * @param index2 second index
     * @param isComparing true if comparing, false if swapping
     */
    void onSwap(int index1, int index2, boolean isComparing);
}
