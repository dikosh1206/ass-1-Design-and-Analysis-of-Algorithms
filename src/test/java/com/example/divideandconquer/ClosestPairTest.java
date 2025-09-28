package com.example.divideandconquer;

import com.example.divideandconquer.algorithms.ClosestPair;
import com.example.divideandconquer.algorithms.Point;
import com.example.divideandconquer.metrics.Metrics;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClosestPairTest {

    @Test
    void testSmallSet() {
        Point[] points = {
                new Point(0, 0),
                new Point(3, 4),
                new Point(7, 1),
                new Point(2, 2)
        };

        Metrics metrics = new Metrics();
        double result = ClosestPair.closestPair(points, metrics);

        // brute force check
        double expected = bruteForce(points);
        assertEquals(expected, result, 1e-9);

        System.out.println("Comparisons: " + metrics.getComparisons());
        System.out.println("Max depth: " + metrics.getMaxDepth());
    }

    @Test
    void testRandomPoints() {
        Random rand = new Random(42);
        Point[] points = new Point[100];
        for (int i = 0; i < points.length; i++) {
            points[i] = new Point(rand.nextDouble() * 1000, rand.nextDouble() * 1000);
        }

        Metrics metrics = new Metrics();
        double result = ClosestPair.closestPair(points, metrics);

        double expected = bruteForce(points);
        assertEquals(expected, result, 1e-9);
    }

    private double bruteForce(Point[] points) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                double dx = points[i].x - points[j].x;
                double dy = points[i].y - points[j].y;
                min = Math.min(min, Math.sqrt(dx * dx + dy * dy));
            }
        }
        return min;
    }
}
