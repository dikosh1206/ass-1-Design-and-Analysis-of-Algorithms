package com.example.divideandconquer.algorithms;

import com.example.divideandconquer.metrics.Metrics;
import com.example.divideandconquer.util.Helpers;

import java.util.Arrays;

public class DeterministicSelect {

    public static int select(int[] arr, int k, Metrics metrics) {
        if (k < 0 || k >= arr.length) {
            throw new IllegalArgumentException("k is out of bounds");
        }
        return select(arr, 0, arr.length - 1, k, metrics);
    }

    private static int select(int[] arr, int left, int right, int k, Metrics metrics) {
        while (true) {
            if (left == right) return arr[left];

            metrics.incrementDepth();

            // Step 1: choose pivot using median-of-medians
            int pivotIndex = medianOfMedians(arr, left, right, metrics);

            // Step 2: partition
            pivotIndex = partition(arr, left, right, pivotIndex, metrics);

            if (k == pivotIndex) {
                metrics.decrementDepth();
                return arr[k];
            } else if (k < pivotIndex) {
                right = pivotIndex - 1; // recurse into left
            } else {
                left = pivotIndex + 1;  // recurse into right
            }

            metrics.decrementDepth();
        }
    }

    private static int partition(int[] arr, int left, int right, int pivotIndex, Metrics metrics) {
        int pivot = arr[pivotIndex];
        Helpers.swap(arr, pivotIndex, right); // move pivot to end
        int storeIndex = left;

        for (int i = left; i < right; i++) {
            metrics.incrementComparisons();
            if (arr[i] < pivot) {
                Helpers.swap(arr, storeIndex, i);
                storeIndex++;
            }
        }
        Helpers.swap(arr, right, storeIndex);
        return storeIndex;
    }

    // Median of Medians pivot selection
    private static int medianOfMedians(int[] arr, int left, int right, Metrics metrics) {
        int n = right - left + 1;
        if (n <= 5) {
            Arrays.sort(arr, left, right + 1);
            return left + n / 2;
        }

        int numMedians = (int) Math.ceil((double) n / 5);
        for (int i = 0; i < numMedians; i++) {
            int subLeft = left + i * 5;
            int subRight = Math.min(subLeft + 4, right);

            Arrays.sort(arr, subLeft, subRight + 1); // sort small group
            int medianIndex = subLeft + (subRight - subLeft) / 2;
            Helpers.swap(arr, left + i, medianIndex); // move median to front
        }

        // recursively find median of medians
        return medianOfMedians(arr, left, left + numMedians - 1, metrics);
    }
}
