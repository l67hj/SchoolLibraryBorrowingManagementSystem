/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.Models;

import java.time.LocalDateTime;

/**
 *
 * @author USER
 */
public class Student {
  private int studentID;
    private String fullName;
    private String course;
    private String phoneNumber;
    private LocalDateTime dateRegistered;

    public Student() {
    }

    public Student(int studentID, String fullName, String course, String phoneNumber, LocalDateTime dateRegistered) {
        this.studentID = studentID;
        this.fullName = fullName;
        this.course = course;
        this.phoneNumber = phoneNumber;
        this.dateRegistered = dateRegistered;
    }

    public int getStudentID() {
        return studentID;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDateTime getDateRegistered() {
        return dateRegistered;
    }

    public void setDateRegistered(LocalDateTime dateRegistered) {
        this.dateRegistered = dateRegistered;
    }
    
    
}
