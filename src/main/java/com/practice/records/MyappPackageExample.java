package com.practice.records;
import com.practice.records.in.*;
import com.practice.records.in.Record;

//import java.lang.Record;

public class MyappPackageExample {
    public static void main(String[] args) {
       Record r = new Record("Hello world!");
       System.out.println(r);
//       r.getClass().isRecord()
    }
}