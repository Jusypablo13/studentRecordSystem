package com.example;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        int choice = 0;
        try (Scanner scanner = new Scanner(System.in)) {
            while (choice != 5) {
                System.out.println("\n╔══════════════════════════════════╗");
                System.out.println("║     STUDENT SYSTEM v1.0          ║");
                System.out.println("╠══════════════════════════════════╣");
                System.out.println("║  1. Register students            ║");
                System.out.println("║  2. View grades                  ║");
                System.out.println("║  3. View statistics              ║");
                System.out.println("║  4. Search student               ║");
                System.out.println("║  5. Exit                         ║");
                System.out.println("╚══════════════════════════════════╝");
                System.out.print("   Please select an option: ");

                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("--- Register New Student ---");
                        System.out.print("Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Age: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Gender: ");
                        String gender = scanner.nextLine();
                        System.out.print("Birth Year: ");
                        int birthYear = scanner.nextInt();
                        System.out.print("Height: ");
                        double height = scanner.nextDouble();
                        System.out.print("Weight: ");
                        double weight = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Student ID: ");
                        String id = scanner.nextLine();
                        System.out.print("GPA: ");
                        double gpa = scanner.nextDouble();
                        scanner.nextLine();
                        System.out.print("Major: ");
                        String major = scanner.nextLine();
                        System.out.print("Grade (0-100): ");
                        double grade = scanner.nextDouble();
                        System.out.print("Type (1. Regular, 2. Scholarship): ");
                        int typeChoice = scanner.nextInt();

                        Student newStudent;
                        if (typeChoice == 2) {
                            newStudent = new ScholarshipStudent(name, age, gender, birthYear, height, weight, id, gpa,
                                    major, grade);
                        } else {
                            newStudent = new RegularStudent(name, age, gender, birthYear, height, weight, id, gpa,
                                    major, grade);
                        }

                        studentList.add(newStudent);
                        studentsGrades.put(name, grade);
                        System.out.println("Student registered successfully as " + newStudent.getType() + " student.");
                        break;

                    case 2:
                        System.out.println("\n--- Student Grades List ---");
                        if (studentList.isEmpty()) {
                            System.out.println("No students registered yet.");
                        } else {
                            for (Student s : studentList) {
                                System.out.print("[" + s.getType() + "] ");
                                s.displayInfo(true);
                            }
                        }
                        break;

                    case 3:
                        System.out.println("\n--- Academic Statistics ---");
                        if (studentList.isEmpty()) {
                            System.out.println("No data available.");
                        } else {
                            double[] gradesArray = getGradesArray();
                            System.out.printf("Average Grade: %.2f%n", calculateAverage(gradesArray));
                            System.out.println("Highest Grade: " + highestGrade(gradesArray));
                            System.out.println("Lowest Grade: " + lowestGrade(gradesArray));
                            System.out.println("Students Passed: " + countPassed(gradesArray));
                        }
                        break;

                    case 4:
                        System.out.print("Enter student name to search: ");
                        String nameToSearch = scanner.nextLine();
                        if (studentsGrades.containsKey(nameToSearch)) {
                            double g = studentsGrades.get(nameToSearch);
                            System.out.println("Student Found!");
                            System.out.println("Grade: " + g);
                            System.out.println("Status: " + getStatus(g));
                        } else {
                            System.out.println("Student not found.");
                        }
                        break;

                    case 5:
                        System.out.println("Exiting the system explorer. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }
        }
    }

    // variables globales para la lista de estudiantes y los estudiantes
    static ArrayList<Student> studentList = new ArrayList<>();
    static HashMap<String, Double> studentsGrades = new HashMap<>();

    // metodo para obtener un array de calificaciones y calcular el promedio
    private static double[] getGradesArray() {
        double[] gArray = new double[studentList.size()];
        for (int i = 0; i < studentList.size(); i++) {
            gArray[i] = studentList.get(i).getGrade();
        }
        return gArray;
    }

    // metodo para calcular el promedio de calificaciones
    public static double calculateAverage(double[] grades) {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }
        // suma de las calificaciones por el metodo sumGrades de manera recursiva
        return sumGrades(grades, grades.length) / grades.length;
    }

    // metodo para obtener el estado de un estudiante con base en su calificacion 70
    // es aprobado y menor a 70 es reprobado
    public static String getStatus(double grade) {
        if (grade >= 70) {
            return "Approved";
        } else {
            return "Failed";
        }
    }

    // metodo para obtener la calificacion mas alta de un array de calificaciones
    // con base en el array de calificaciones
    public static double highestGrade(double[] grades) {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }
        double highest = grades[0];
        for (double grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
        }
        return highest;
    }

    // metodo para obtener la calificacion mas baja de un array de calificaciones
    // con base en el array de calificaciones
    public static double lowestGrade(double[] grades) {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }
        double lowest = grades[0];
        for (double grade : grades) {
            if (grade < lowest) {
                lowest = grade;
            }
        }
        return lowest;
    }

    // metodo para obtener el numero de estudiantes aprobados con base en el array
    // de calificaciones
    public static int countPassed(double[] grades) {
        if (grades == null || grades.length == 0) {
            return 0;
        }
        int count = 0;
        for (double grade : grades) {
            if (grade >= 70) {
                count++;
            }
        }
        return count;
    }

    // metodo para obtener la suma de las calificaciones con base en el array de
    // calificaciones de manera recursiva
    public static double sumGrades(double[] grades, int i) {
        if (grades == null || i <= 0) {
            return 0.0;
        }
        return grades[i - 1] + sumGrades(grades, i - 1);
    }
}