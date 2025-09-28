package com.example.divideandconquer.algorithms;

import com.example.divideandconquer.metrics.Metrics;
import com.example.divideandconquer.util.Helpers;

import java.util.Random;

public class QuickSort {

    private static final Random rand = new Random();

    public static void sort(int[] arr, Metrics metrics) {
        quickSort(arr, 0, arr.length - 1, metrics);
    }

    private static void quickSort(int[] arr, int left, int right, Metrics metrics) {
        while (left < right) {
            metrics.incrementDepth();

            // choose random pivot
            int pivotIndex = left + rand.nextInt(right - left + 1);
            int pivot = arr[pivotIndex];
            Helpers.swap(arr, pivotIndex, right); // move pivot to end

            // partition
            int partitionIndex = partition(arr, left, right, pivot, metrics);

            // Recurse on smaller side first to bound stack depth
            if (partitionIndex - left < right - partitionIndex) {
                quickSort(arr, left, partitionIndex - 1, metrics);
                left = partitionIndex + 1; // tail recursion
            } else {
                quickSort(arr, partitionIndex + 1, right, metrics);
                right = partitionIndex - 1; // tail recursion
            }

            metrics.decrementDepth();
        }
    }

    private static int partition(int[] arr, int left, int right, int pivot, Metrics metrics) {
        int i = left;
        for (int j = left; j < right; j++) {
            metrics.incrementComparisons();
            if (arr[j] < pivot) {
                Helpers.swap(arr, i, j);
                i++;
            }
        }
        Helpers.swap(arr, i, right); // move pivot into place
        return i;
    }
}
