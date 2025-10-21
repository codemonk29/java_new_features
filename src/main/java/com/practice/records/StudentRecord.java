package com.practice.records;

public record StudentRecord(int id, String name) {
//    private String instanceVarAllowedCheck; Instance field is not allowed in records
    public StudentRecord {
        if(id < 0)
            throw new IllegalArgumentException();
    }

    //Explicit declaration of accessor method
    public int id(){
        return this.id;
    }
}
