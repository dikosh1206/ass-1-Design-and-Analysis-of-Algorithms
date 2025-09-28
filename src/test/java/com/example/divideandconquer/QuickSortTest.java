package com.example.divideandconquer;

import com.example.divideandconquer.algorithms.QuickSort;
import com.example.divideandconquer.metrics.Metrics;
import com.example.divideandconquer.util.Helpers;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class QuickSortTest {

    @Test
    void testQuickSortCorrectness() {
        int[] arr = {9, 3, 7, 1, 8, 2, 5};
        int[] expected = arr.clone();
        Arrays.sort(expected);

        Metrics metrics = new Metrics();
        QuickSort.sort(arr, metrics);

        assertTrue(Arrays.equals(arr, expected));
        System.out.println("Comparisons: " + metrics.getComparisons());
        System.out.println("Max depth: " + metrics.getMaxDepth());
    }

    @Test
    void testQuickSortRandomizedArray() {
        int[] arr = new int[1000];
        for (int i = 0; i < arr.length; i++) arr[i] = i;
        Helpers.shuffle(arr);

        int[] expected = arr.clone();
        Arrays.sort(expected);

        Metrics metrics = new Metrics();
        QuickSort.sort(arr, metrics);

        assertTrue(Arrays.equals(arr, expected));
        System.out.println("Randomized test passed, max depth: " + metrics.getMaxDepth());
    }
}
