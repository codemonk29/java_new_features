package com.practice;

import com.practice.records.Pair;
import com.practice.records.RectanglePair;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestRectanglePair {
    @Test
    public void testRectanglePair(){
        RectanglePair rectanglePair1 = new RectanglePair(1d, 2d);
        RectanglePair rectanglePair2 = new RectanglePair(new Pair<Double>(2.0,3.0));
        RectanglePair rectanglePair3 = new RectanglePair(new Pair<>(2.0,3.0));
        RectanglePair rectanglePair4 = new RectanglePair(new Pair(2.0,3.0));
        RectanglePair rectanglePair5 = new RectanglePair(new Pair(2d,3d));
    }
}
