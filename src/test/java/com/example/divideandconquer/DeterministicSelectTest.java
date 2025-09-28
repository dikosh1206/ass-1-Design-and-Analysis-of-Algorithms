package com.example.divideandconquer;

import com.example.divideandconquer.algorithms.DeterministicSelect;
import com.example.divideandconquer.metrics.Metrics;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeterministicSelectTest {

    @Test
    void testSelectSmallArray() {
        int[] arr = {7, 2, 1, 9, 5};
        Metrics metrics = new Metrics();

        int k = 2; // 3rd smallest (0-based index)
        int result = DeterministicSelect.select(arr.clone(), k, metrics);

        int[] expected = arr.clone();
        Arrays.sort(expected);
        assertEquals(expected[k], result);
    }

    @Test
    void testSelectRandomArrays() {
        Random rand = new Random();
        for (int t = 0; t < 100; t++) {
            int[] arr = rand.ints(50, 0, 1000).toArray();
            int k = rand.nextInt(arr.length);

            Metrics metrics = new Metrics();
            int result = DeterministicSelect.select(arr.clone(), k, metrics);

            int[] expected = arr.clone();
            Arrays.sort(expected);
            assertEquals(expected[k], result);
        }
    }
}
