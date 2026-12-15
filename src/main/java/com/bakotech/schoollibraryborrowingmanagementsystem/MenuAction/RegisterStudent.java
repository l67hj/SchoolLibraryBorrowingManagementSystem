/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.StudentDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Student;
import java.util.Scanner;

/**
 *
 * @author USER
 */
public class RegisterStudent implements IBookkeeperAction {

    private final StudentDAO studentDAO;
    private final Scanner input;
    private String fullName;
    private String course;
    private String phoneNumber;
    private boolean canRegister;

    public RegisterStudent(StudentDAO studentDAO, Scanner input) {
        this.studentDAO = studentDAO;
        this.input = input;
    }

    @Override
    public void start(Bookkeeper user) {

        while (true) {
            System.out.println("\n========== REGISTER NEW STUDENT ==========");

            System.out.print("Enter full name: ");
            fullName = input.nextLine().trim();

            if (fullName.isEmpty()) {
                System.out.println("Full name cannot be empty.");
                continue;
            }

            System.out.print("Enter course: ");
            course = input.nextLine().trim();

            if (course.isEmpty()) {
                System.out.println("Course cannot be empty.");
                continue;
            }

            System.out.print("Enter phone number: ");
            phoneNumber = input.nextLine().trim();

            if (phoneNumber.isEmpty()) {
                System.out.println("Phone number cannot be empty.");
                continue;
            }
            StringBuilder finalReview = new StringBuilder("\n========== STUDENT DETAILS ==========\n");

            finalReview.append("Full Name: ").append(fullName).append("\n");
            finalReview.append("Course: ").append(course).append("\n");
            finalReview.append("Phone Number: ").append(phoneNumber).append("\n");

            System.out.println(finalReview);

            System.out.println("Are you sure you want to register this student? (Y/N)");
            String answer = input.nextLine().trim();

            canRegister = answer.equalsIgnoreCase("Y");

            if (!canRegister) {
                System.out.println("Student registration cancelled.");
                return;
            }

            Student student = new Student();

            student.setFullName(fullName);
            student.setCourse(course);
            student.setPhoneNumber(phoneNumber);

            System.out.println("\nRegistering Student..................");

            int success = studentDAO.registerStudent(student);

            if (success <= 0) {
                System.out.println("Failed to register student. Please try again.");
                return;
            }

            System.out.println("\n" + fullName + " registered successfully!");
            System.out.println("Generated Student ID: " + student.getStudentID());

            break;
        }
    }

    @Override
    public String toString() {
        return "Register New Student";
    }
}
