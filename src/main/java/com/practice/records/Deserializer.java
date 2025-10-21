package com.practice.records;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserializer {
    static void main() throws IOException, ClassNotFoundException {
        try (var fis = new FileInputStream("data.ser");
             var ois = new ObjectInputStream(fis)) {
            while (true){
                try {
                    Object object = ois.readObject();
                    System.out.println(object);
                }catch (Exception e){
                    break;
                }
            }
        }
    }
}
