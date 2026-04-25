package com.sortingvisualizer.algorithm;

/**
 * Quick Sort concrete implementation
 * Efficient divide-and-conquer sorting algorithm
 */
public class QuickSort extends BaseSort {

    public QuickSort(long delayTime, SwapCallback callback) {
        super(delayTime, callback);
    }

    /**
     * Implements quick sort algorithm
     * Time Complexity: O(n log n) average, O(n²) worst
     * Space Complexity: O(log n) due to recursion
     * @param array the array to sort
     */
    @Override
    public void sort(int[] array) {
        this.array = array;
        if (array.length > 0) {
            quickSort(0, array.length - 1);
        }
    }

    /**
     * Recursive quicksort helper
     * @param low starting index
     * @param high ending index
     */
    private void quickSort(int low, int high) {
        if (low < high) {
            int pi = partition(low, high);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    /**
     * Partitions the array around a pivot element
     * @param low starting index
     * @param high ending index
     * @return partition index
     */
    private int partition(int low, int high) {
        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            // Notify about comparison
            notifySwap(j, high, true);

            if (array[j] < pivot) {
                i++;
                swap(i, j);
                notifySwap(i, j, false);
            }
        }

        swap(i + 1, high);
        notifySwap(i + 1, high, false);
        return i + 1;
    }
}
