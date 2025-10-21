package com.practice.records;

import java.io.Serializable;

public record RangeRecord(int hi, int lo) implements Serializable {
}
