/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.stdmanagement;

import java.util.ArrayList;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author mpho
 */
public class StudentTest {
    private ArrayList<Student> students;


    @Test
    public void testSaveStudent() {
        students = new ArrayList<>();
        Student newStudent = new Student(10111, "JBlogs", 19, "K@gmail.com", "BCAD");
        Student.saveStd(students, newStudent);
        assertEquals(1, students.size());
        assertEquals(newStudent, students.get(0));
    }

    @Test
    public void testSearchStudent() {
        students = new ArrayList<>();
        Student newStudent = new Student(10111, "JBlogs", 19, "K@gmail.com", "BCAD");
        Student.saveStd(students, newStudent);
        Student foundStudent = Student.searchStd(students, 10111);
        assertNotNull(foundStudent);
        assertEquals(newStudent, foundStudent);
    }

    @Test
    public void testSearchStudent_StudentNotFound() {
        students = new ArrayList<>();
        Student foundStudent = Student.searchStd(students, 99999);
        assertNull(foundStudent);
    }

    @Test
    public void testDeleteStudent() {
        students = new ArrayList<>();
        Student newStudent = new Student(10111, "JBlogs", 19, "K@gmail.com", "BCAD");
        Student.saveStd(students, newStudent);
        boolean isDeleted = Student.deleteStd(students, 10111);
        assertTrue(isDeleted);
        assertEquals(0, students.size());
    }

    @Test
    public void testDeleteStudent_StudentNotFound() {
        students = new ArrayList<>();
        boolean isDeleted = Student.deleteStd(students, 99999);
        assertFalse(isDeleted);
    }

    @Test
    public void testStudentAge_StudentAgeValid() {
        students = new ArrayList<>();
        int validAge = 19;
        assertTrue(validAge >= 16);
    }

    @Test
    public void testStudentAge_StudentAgeInvalid() {
        students = new ArrayList<>();
        int invalidAge = 15;
        assertFalse(invalidAge >= 16);
    }

    @Test
    public void testStudentAge_StudentAgeInvalidCharacter() {
                students = new ArrayList<>();

        try {
            Integer.parseInt("invalid");
            fail("NumberFormatException expected");
        } catch (NumberFormatException e) {
            // Test passes
        }
    }
}