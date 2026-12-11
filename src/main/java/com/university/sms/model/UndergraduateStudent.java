
package com.university.sms.model;

public class UndergraduateStudent extends Student {

    public UndergraduateStudent(long id, String firstName, String lastName,
                                String email, double gpa) {

        super(id, firstName, lastName, email, gpa);
    }

    @Override
    public double calculateGPA() {
        return Math.round(getGpa() * 100.0) / 100.0;
    }

    @Override
    public String getStudentType() {
        return "UNDERGRADUATE";
    }
}
