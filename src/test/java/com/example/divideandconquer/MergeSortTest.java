package com.example.divideandconquer;

import com.example.divideandconquer.algorithms.MergeSort;
import com.example.divideandconquer.metrics.Metrics;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MergeSortTest {

    @Test
    void testMergeSortCorrectness() {
        int[] arr = {5, 2, 9, 1, 5, 6};
        int[] expected = arr.clone();
        Arrays.sort(expected);

        Metrics metrics = new Metrics();
        MergeSort.sort(arr, metrics);

        assertTrue(Arrays.equals(arr, expected));
        System.out.println("Comparisons: " + metrics.getComparisons());
        System.out.println("Max depth: " + metrics.getMaxDepth());
    }
}
