package com.sortingvisualizer.util;

import java.util.Random;

/**
 * Utility class for generating random arrays
 */
public class ArrayGenerator {
    private static final Random random = new Random();

    private ArrayGenerator() {
        // Private constructor to prevent instantiation
    }

    /**
     * Generates a random array of integers
     * @param size the size of the array
     * @return array filled with random integers from 1 to size
     */
    public static int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(size) + 1;
        }
        return array;
    }

    /**
     * Generates an array with sequential values
     * @param size the size of the array
     * @return array with values 1 to size
     */
    public static int[] generateSequentialArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = i + 1;
        }
        return array;
    }
}
