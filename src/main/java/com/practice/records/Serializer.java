package com.practice.records;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serializer {
    static void main() throws IOException {
        try (var fos = new FileOutputStream("data.ser", true);
             var oos = new ObjectOutputStream(fos)) {
             oos.writeObject(new RangeRecord(1,2));
             oos.writeObject(new RangeClass(3,4));
        }
    }
}
