package com.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class TestJavaVersion {
    @Test
    public void testJavaVersionIs25() {
        String version = System.getProperty("java.version");
        System.out.println("Running on Java version: " + version);

        // Java 25 versions start with "25"
        assertTrue(version.startsWith("25"),
                "Expected Java 25 but was running on: " + version);
    }
}
