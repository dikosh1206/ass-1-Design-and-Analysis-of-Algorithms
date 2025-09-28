package com.example.divideandconquer.metrics;

public class Metrics {
    private long comparisons = 0;
    private long allocations = 0;
    private int depth = 0;
    private int maxDepth = 0;

    public void incrementComparisons() { comparisons++; }
    public long getComparisons() { return comparisons; }

    public void incrementAllocations() { allocations++; }
    public long getAllocations() { return allocations; }

    public void incrementDepth() {
        depth++;
        maxDepth = Math.max(maxDepth, depth);
    }
    public void decrementDepth() { depth--; }
    public int getMaxDepth() { return maxDepth; }
}
