package com.practice.records;

public record RectanglePair(double length, double width){
    public RectanglePair(Pair<Double> cornor){
        this(cornor.x(), cornor.y());
    }
}