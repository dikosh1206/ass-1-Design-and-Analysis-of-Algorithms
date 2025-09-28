package com.example.divideandconquer.algorithms;

import com.example.divideandconquer.metrics.Metrics;

import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {

    public static double closestPair(Point[] points, Metrics metrics) {
        // sort by x
        Point[] pointsByX = points.clone();
        Arrays.sort(pointsByX, Comparator.comparingDouble(p -> p.x));

        Point[] pointsByY = points.clone();
        Arrays.sort(pointsByY, Comparator.comparingDouble(p -> p.y));

        return closestPairRec(pointsByX, pointsByY, 0, points.length - 1, metrics);
    }

    private static double closestPairRec(Point[] px, Point[] py, int left, int right, Metrics metrics) {
        metrics.incrementDepth();

        int n = right - left + 1;
        if (n <= 3) {
            double min = Double.POSITIVE_INFINITY;
            for (int i = left; i <= right; i++) {
                for (int j = i + 1; j <= right; j++) {
                    metrics.incrementComparisons();
                    min = Math.min(min, dist(px[i], px[j]));
                }
            }
            metrics.decrementDepth();
            return min;
        }

        int mid = (left + right) / 2;
        double midX = px[mid].x;

        // split py into two arrays
        Point[] pyl = new Point[mid - left + 1];
        Point[] pyr = new Point[right - mid];
        int li = 0, ri = 0;
        for (Point p : py) {
            if (p.x <= midX) pyl[li++] = p;
            else pyr[ri++] = p;
        }

        double dLeft = closestPairRec(px, pyl, left, mid, metrics);
        double dRight = closestPairRec(px, pyr, mid + 1, right, metrics);
        double d = Math.min(dLeft, dRight);

        // strip check
        Point[] strip = Arrays.stream(py)
                .filter(p -> Math.abs(p.x - midX) < d)
                .toArray(Point[]::new);

        double dStrip = d;
        for (int i = 0; i < strip.length; i++) {
            for (int j = i + 1; j < strip.length && (strip[j].y - strip[i].y) < d; j++) {
                metrics.incrementComparisons();
                dStrip = Math.min(dStrip, dist(strip[i], strip[j]));
            }
        }

        metrics.decrementDepth();
        return Math.min(d, dStrip);
    }

    private static double dist(Point a, Point b) {
        double dx = a.x - b.x;
        double dy = a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
