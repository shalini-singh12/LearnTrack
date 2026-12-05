package com.airtribe.learntrack.entity;

public class Student extends Person {
    private int batch;
    private boolean active;

    //calling parent constructor using super
    public Student(int id, String firstName, String lastName, String email, int batch, boolean active) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = active;
    }

    //constructor overloading by removing email parameter
    public Student(int id, String firstName, String lastName, int batch, boolean active) {
        this(id, firstName, lastName, "", batch, active);
    }


    public int getBatch() {
        return this.batch;
    }

    public void setBatch(int batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return this.active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Batch no- " + batch + ")";
    }

}
