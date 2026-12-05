package com.airtribe.learntrack.entity;

public class Student extends Person{
    private String batch;
    private boolean active;
    public Student(){
        super();
        this.batch = "b1";
        this.active = false;
    }
    // Constructor with email
    public Student(int id, String firstName, String lastName,
                   String email, String batch) {

        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    // Constructor without email
    public Student(int id, String firstName, String lastName,
                   String batch) {

        super(id, firstName, lastName, null);
        this.batch = batch;
        this.active = true;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        return super.getDisplayName()+" "+ this.batch;
    }

    @Override
    public String toString() {
        return "Student ID: " + getId()
                + ", First Name : " + getFirstName()
                + ", Last Name: " + getLastName()
                + ", Email: " + getEmail()
                + ", Batch: " + batch
                + ", Active: " + active;
    }
}
