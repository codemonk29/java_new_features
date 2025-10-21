package com.practice.records;

import java.io.Serializable;
import java.util.Objects;

public class RangeClass implements Serializable {
    private int hi;
    private int lo;

    public RangeClass(int lo, int hi) {
        this.lo = lo;
        this.hi = hi;
    }
    public int lo() { return lo; }
    public int hi() { return hi; }
    @Override public boolean equals(Object other) {
        if (other instanceof RangeClass that
                && this.lo == that.lo && this.hi == that.hi) {
            return true;
        }
        return false;
    }
    @Override public int hashCode() {
        return Objects.hash(lo, hi);
    }
    @Override public String toString() {
        return String.format("%s[lo=%d, hi=%d]", getClass().getName(), lo, hi);
    }
}
