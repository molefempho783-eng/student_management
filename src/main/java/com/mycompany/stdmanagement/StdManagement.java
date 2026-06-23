/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.stdmanagement;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author mpho
 */
public class StdManagement {
  
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("Enter 1 to launch menu or any other key to exit:");
            String startInput = scanner.nextLine();

            if (!startInput.equals("1")) {
                running = false;
                break;
            }

            System.out.println("Please select one of the following menu items:");
            System.out.println("1. Capture a new student");
            System.out.println("2. Search for a student");
            System.out.println("3. Delete a student");
            System.out.println("4. Print student report");
            System.out.println("5. Exit application");

            String menuInput = scanner.nextLine();

            switch (menuInput) {
                case "1":
                    captureStudent(scanner, students);
                    break;
                case "2":
                    searchStudent(scanner, students);
                    break;
                case "3":
                    deleteStudent(scanner, students);
                    break;
                case "4":
                    Student.stdReport(students);
                    break;
                case "5":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        System.out.println("Application exited.");
    }

    // Method to capture a new student
    public static void captureStudent(Scanner scanner, ArrayList<Student> students) {
        System.out.print("Enter student ID: ");
        int studentId = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();

        int studentAge = 0;
        while (true) {
            System.out.print("Enter student age: ");
            try {
                studentAge = Integer.parseInt(scanner.nextLine());
                if (studentAge >= 16) break;
                else System.out.println("Age must be 16 or older.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        System.out.print("Enter student email: ");
        String studentEmail = scanner.nextLine();

        System.out.print("Enter student course: ");
        String studentCourse = scanner.nextLine();

        Student newStudent = new Student(studentId, studentName, studentAge, studentEmail, studentCourse);
        Student.saveStd(students, newStudent);
    }

    // Method to search for a student
    public static void searchStudent(Scanner scanner, ArrayList<Student> students) {
        System.out.print("Enter student ID to search: ");
        int studentId = Integer.parseInt(scanner.nextLine());

        Student foundStudent = Student.searchStd(students, studentId);
        if (foundStudent != null) {
            System.out.println("ID: " + foundStudent.getStdId() + 
                               ", Name: " + foundStudent.getStdName() +
                               ", Age: " + foundStudent.getStdAge() +
                               ", Email: " + foundStudent.getStdEmail() +
                               ", Course: " + foundStudent.getStdCourse());
        } else {
            System.out.println("Student not found.");
        }
    }

    // Method to delete a student
    public static void deleteStudent(Scanner scanner, ArrayList<Student> students) {
        System.out.print("Enter student ID to delete: ");
        int studentId = Integer.parseInt(scanner.nextLine());

        System.out.print("Are you sure you want to delete this student? (yes/no): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {
            boolean deleted = Student.deleteStd(students, studentId);
            if (deleted) {
                System.out.println("Student successfully deleted.");
            } else {
                System.out.println("Student not found.");
            }
        } else {
            System.out.println("Deletion canceled.");
        }
    }
}

