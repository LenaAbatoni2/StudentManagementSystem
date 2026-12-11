
package com.university.sms.model;

public abstract class Student {

    private long id;
    private String firstName;
    private String lastName;
    private String email;
    private double gpa;

    // Constructor
    protected Student(long id, String firstName, String lastName,
                      String email, double gpa) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        setGpa(gpa);
    }

    // Abstract methods
    public abstract double calculateGPA();

    public abstract String getStudentType();

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        if (gpa < 0 || gpa > 4) {
            throw new IllegalArgumentException(
                    "GPA must be between 0 and 4."
            );
        }

        this.gpa = gpa;
    }

    // toString method
    @Override
    public String toString() {
        return id + " | " + firstName + " " + lastName
                + " | " + email
                + " | " + getStudentType()
                + " | GPA: " + calculateGPA();
    }
}
