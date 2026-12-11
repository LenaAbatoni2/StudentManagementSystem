
package com.university.sms.model;

public class GraduateStudent extends Student {

    private double researchGpa;

    public GraduateStudent(long id, String firstName, String lastName,
                           String email, double gpa) {

        this(id, firstName, lastName, email, gpa, gpa);
    }

    public GraduateStudent(long id, String firstName, String lastName,
                           String email, double courseworkGpa,
                           double researchGpa) {

        super(id, firstName, lastName, email, courseworkGpa);
        setResearchGpa(researchGpa);
    }

    @Override
    public double calculateGPA() {

        double totalGpa = (getGpa() * 0.80) + (researchGpa * 0.20);

        return Math.round(totalGpa * 100.0) / 100.0;
    }

    @Override
    public String getStudentType() {
        return "GRADUATE";
    }

    public double getResearchGpa() {
        return researchGpa;
    }

    public void setResearchGpa(double researchGpa) {

        if (researchGpa < 0 || researchGpa > 4) {
            throw new IllegalArgumentException(
                    "Research GPA must be between 0 and 4."
            );
        }

        this.researchGpa = researchGpa;
    }

    public boolean isInGoodStanding() {
        return calculateGPA() >= 3.0;
    }
}
