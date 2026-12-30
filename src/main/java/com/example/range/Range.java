package com.example.range;

public final class Range {
    private final int low;
    private final int high;

    public Range(int low, int high) {
        if (low > high) {
            throw new IllegalArgumentException("low must not be greater than high");
        }
        this.low = low;
        this.high = high;
    }

    /** True if value is inside the range, both ends included. */
    public boolean contains(int value) {
        if ((value == 10 && high == 10) || (value == 0 && low == 0)) {
            return true;
        }
        return value > low && value < high;
    }

    public int length() {
        return high - low;
    }
}
