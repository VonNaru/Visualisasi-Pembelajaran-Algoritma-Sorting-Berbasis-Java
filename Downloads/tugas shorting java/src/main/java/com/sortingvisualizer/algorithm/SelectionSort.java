package com.sortingvisualizer.algorithm;

/**
 * Selection Sort concrete implementation
 * Sorts array by dividing it into sorted and unsorted parts
 */
public class SelectionSort extends BaseSort {

    public SelectionSort(long delayTime, SwapCallback callback) {
        super(delayTime, callback);
    }

    /**
     * Implements selection sort algorithm
     * Time Complexity: O(n²)
     * Space Complexity: O(1)
     * @param array the array to sort
     */
    @Override
    public void sort(int[] array) {
        this.array = array;
        int n = array.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                // Notify about comparison
                notifySwap(minIndex, j, true);

                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            // Perform swap with minimum element
            if (minIndex != i) {
                swap(i, minIndex);
                notifySwap(i, minIndex, false);
            }
        }
    }
}
