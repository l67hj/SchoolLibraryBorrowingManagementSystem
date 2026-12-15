/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.MenuAction;

import com.bakotech.schoollibraryborrowingmanagementsystem.DAO.StudentDAO;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Bookkeeper;
import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Student;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 *
 * @author USER
 */
public class ViewRegisterStudents implements IBookkeeperAction {

    private final StudentDAO studentDAO;

    public ViewRegisterStudents(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    @Override
    public void start(Bookkeeper user) {

        List<Student> students = studentDAO.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("\nNo registered students found.");
            return;
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

        System.out.println("\n==========================================================================");
        System.out.println("                         REGISTERED STUDENTS");
        System.out.println("==========================================================================");

        System.out.printf("%-8s %-20s %-20s %-17s %-20s%n", "STUDENT ID", "FULL NAME", "COURSE",
                "PHONE NUMBER", "DATE REGISTERED");

        System.out.println("--------------------------------------------------------------------------");

        for (int i = 0; i < students.size(); i++) {

            Student student = students.get(i);

            String date = student.getDateRegistered() == null
                    ? "-"
                    : student.getDateRegistered().format(formatter);

            System.out.printf("%-10s %-20s %-20s %-17s %-20s%n",
                    String.format("STD%04d", student.getStudentID()),
                    student.getFullName(), student.getCourse(), student.getPhoneNumber(), date);

        }
    }

    @Override
    public String toString() {
        return "View Registered Students";
    }
}
