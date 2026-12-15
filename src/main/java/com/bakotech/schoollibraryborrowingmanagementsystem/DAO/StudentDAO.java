/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.bakotech.schoollibraryborrowingmanagementsystem.DAO;

import com.bakotech.schoollibraryborrowingmanagementsystem.Models.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USER
 */
public class StudentDAO {

    private final Connection cn;

    public StudentDAO(Connection cn) {
        this.cn = cn;
    }

    public boolean studentExists(int studentID) {

        String sql = "SELECT StudentID FROM Students WHERE StudentID = ?";

        try (PreparedStatement pst = cn.prepareStatement(sql)) {

            pst.setInt(1, studentID);

            try (ResultSet rs = pst.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Unable to check student: " + e.getMessage());
            return false;
        }
    }

    public int registerStudent(Student student) {

        String sql = "INSERT INTO Students " + "(FullName, Course, PhoneNumber) " + "VALUES (?, ?, ?)";
        try (PreparedStatement pst = cn.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            pst.setString(1, student.getFullName());
            pst.setString(2, student.getCourse());
            pst.setString(3, student.getPhoneNumber());

            int result = pst.executeUpdate();

            if (result > 0) {

                try (ResultSet rs = pst.getGeneratedKeys()) {

                    if (rs.next()) {
                        student.setStudentID(rs.getInt(1));
                    }
                }
            }

            return result;

        } catch (SQLException e) {
            System.out.println("Unable to register student: " + e.getMessage());
            return -1;
        }
    }

    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM Students ORDER BY StudentID";

        try (PreparedStatement pst = cn.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Student student = new Student();

                student.setStudentID(rs.getInt("StudentID"));
                student.setFullName(rs.getString("FullName"));
                student.setCourse(rs.getString("Course"));
                student.setPhoneNumber(rs.getString("PhoneNumber"));

                Timestamp timestamp = rs.getTimestamp("DateRegistered");

                if (timestamp != null) {
                    student.setDateRegistered(timestamp.toLocalDateTime());
                }

                students.add(student);
            }

        } catch (SQLException e) {
            System.out.println("Unable to retrieve students: " + e.getMessage());
        }

        return students;
    }
}
