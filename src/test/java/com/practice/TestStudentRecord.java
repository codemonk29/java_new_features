package com.practice;

import com.practice.records.StudentRecord;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TestStudentRecord {
    @Test
    public void testStudentRecord(){
        StudentRecord studentRecord = new StudentRecord(1, "Raj");
        Assertions.assertEquals(1, studentRecord.id());
        Assertions.assertEquals("Raj", studentRecord.name());
    }
}
