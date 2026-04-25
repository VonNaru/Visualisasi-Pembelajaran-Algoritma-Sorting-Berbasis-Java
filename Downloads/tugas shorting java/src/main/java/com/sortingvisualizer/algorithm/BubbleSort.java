package com.sortingvisualizer.algorithm;

/**
 * Bubble Sort concrete implementation
 * Sorts array by repeatedly stepping through the list and comparing adjacent elements
 */
public class BubbleSort extends BaseSort {

    public BubbleSort(long delayTime, SwapCallback callback) {
        super(delayTime, callback);
    }

    /**
     * Implements bubble sort algorithm
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     * @param array the array to sort
     */
    @Override
    public void sort(int[] array) {
        this.array = array;
        int n = array.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Notify about comparison
                notifySwap(j, j + 1, true);

                // Perform swap if needed
                if (array[j] > array[j + 1]) {
                    swap(j, j + 1);
                    notifySwap(j, j + 1, false);
                }
            }
        }
    }
}
