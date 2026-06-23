/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stdmanagement;

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author mpho
 */
public class Student {
    private int stdId;
    private String stdName;
    private int stdAge;
    private String stdEmail;
    private String stdCourse;

    public Student(int stdId, String stdName, int stdAge, String stdEmail, String stdCourse) {
        this.stdId = stdId;
        this.stdName = stdName;
        this.stdAge = stdAge;
        this.stdEmail = stdEmail;
        this.stdCourse = stdCourse;
    }

    public int getStdId() {
        return stdId;
    }

    public String getStdName() {
        return stdName;
    }

    public int getStdAge() {
        return stdAge;
    }

    public String getStdEmail() {
        return stdEmail;
    }

    public String getStdCourse() {
        return stdCourse;
    }

    public static void saveStd(ArrayList<Student> students, Student newStudent) {
        students.add(newStudent);
        System.out.println("Student details have been successfully saved.");
    }

    public static Student searchStd(ArrayList<Student> students, int studentId) {
        for (Student student : students) {
            if (student.getStdId() == studentId) {
                return student;
            }
        }
        return null;
    }

    public static boolean deleteStd(ArrayList<Student> students, int studentId) {
        Student studentToRemove = searchStd(students, studentId);
        if (studentToRemove != null) {
            students.remove(studentToRemove);
            return true;
        }
        return false;
    }

    public static void stdReport(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students available.");
        } else {
            for (Student student : students) {
                System.out.println("ID: " + student.getStdId() + 
                                   ", Name: " + student.getStdName() +
                                   ", Age: " + student.getStdAge() +
                                   ", Email: " + student.getStdEmail() +
                                   ", Course: " + student.getStdCourse());
            }
        }
    }
}

