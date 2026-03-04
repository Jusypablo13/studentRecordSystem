package com.example;

public class Student extends Person {
    private String studentId;
    private double gpa;
    private String major;
    private double grade;

    public String getStatus() {
        if (grade >= 70) {
            return "Approved";
        } else {
            return "Failed";
        }
    }

    public String getType() {
        return "Student";
    }

    public void displayInfo() {
        System.out.println("Student: " + getName() + " | Grade: " + grade);
    }

    public void displayInfo(boolean showStatus) {
        if (showStatus) {
            System.out.println("Student: " + getName() + " | Grade: " + grade + " | Status: " + getStatus());
        } else {
            displayInfo();
        }
    }

    public Student(String name, int age, String gender, int birthYear, double height, double weight, String studentId,
            double gpa, String major, double grade) {
        super(name, age, gender, birthYear, height, weight);
        this.studentId = studentId;
        this.gpa = gpa;
        this.major = major;
        this.grade = grade;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
}
