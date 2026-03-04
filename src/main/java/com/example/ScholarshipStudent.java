package com.example;

public class ScholarshipStudent extends Student {
    public ScholarshipStudent(String name, int age, String gender, int birthYear, double height, double weight,
            String studentId,
            double gpa, String major, double grade) {
        super(name, age, gender, birthYear, height, weight, studentId, gpa, major, grade);
    }

    @Override
    public String getType() {
        return "Scholarship";
    }
}
