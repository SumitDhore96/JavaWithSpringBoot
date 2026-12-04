package com.techforge.jdbc;

import java.sql.*;

/** DAO class: all SQL operations for the students table. */
public class StudentDAO {
    // public void displayAll() {
    // String sql = "SELECT student_id,full_name,email,age,course FROM students
    // ORDER BY student_id";
    // try (Connection c = DBConnection.getConnection();
    // PreparedStatement ps = c.prepareStatement(sql);
    // ResultSet rs = ps.executeQuery()) {
    // System.out.printf("%-8s %-22s %-28s %-5s %-18s%n", "ID", "NAME", "EMAIL",
    // "AGE", "COURSE");
    // while (rs.next())
    // System.out.printf("%-8d %-22s %-28s %-5d %-18s%n", rs.getInt("student_id"),
    // rs.getString("full_name"),
    // rs.getString("email"), rs.getInt("age"), rs.getString("course"));
    // } catch (SQLException e) {
    // error(e);
    // }
    // }

    public void displayAll() {

        String sql = "SELECT student_id, full_name, email, age, " +
                "course, interested_subject FROM students " +
                "ORDER BY student_id";

        try (Connection c = DBConnection.getConnection();
    String sql = "SELECT vehicle_id, brand, challan, challan_no, challan_category, amount, owner_name, owner_mobile " +
                 "FROM vehicle ORDER BY vehicle_id";

    try (Connection c = DBConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            System.out.println("Vehicle ID: " + rs.getInt("vehicle_id"));
            System.out.println("Brand Name: " + rs.getString("brand"));
            System.out.println("Challan Number: " + rs.getBigDecimal("challan_no"));
            System.out.println("Challan Category: " + rs.getString("challan_category"));
            System.out.println("Amount: " + rs.getBigDecimal("amount"));
            System.out.println("Owner Name: " + rs.getString("owner_name"));
            System.out.println("Owner Mobile: " + rs.getBigDecimal("owner_mobile"));
            System.out.println("--------------------------------");
        }

    } catch (SQLException e) {
        System.out.println(e);
    }) {

            while (rs.next()) {
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("full_name"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Interested Subject: " +
                        rs.getString("interested_subject"));
                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            error(e);
        }
    }

    // public void add(int id, String name, String email, int age, String course) {
    // String sql = "INSERT INTO
    // students(student_id,full_name,email,age,course,String interestedSubject)
    // VALUES(?,?,?,?,?,?)";
    // try (Connection c = DBConnection.getConnection();
    // PreparedStatement ps = c.prepareStatement(sql)) {
    // ps.setInt(1, id);
    // ps.setString(2, name);
    // ps.setString(3, email);
    // ps.setInt(4, age);
    // ps.setString(5, course);
    // ps.setString(6, interestedSubject); // Set the interested_subject parameter
    // System.out.println(ps.executeUpdate() + " student row(s) inserted.");
    // } catch (SQLException e) {
    // error(e);
    // }
    // }

    public void add(int id, String name, String email, int age,
            String course, String interestedSubject) {

        String sql = "INSERT INTO students " +
                "(student_id, full_name, email, age, course, interested_subject) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setInt(4, age);
            ps.setString(5, course);
            ps.setString(6, interestedSubject);

            System.out.println(ps.executeUpdate() + " student row(s) inserted.");

        } catch (SQLException e) {
            error(e);
        }
    }

    public void updateCourse(int id, String course) {
        String sql = "UPDATE students SET course=? WHERE student_id=?";
        try (Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, course);
            ps.setInt(2, id);
            int n = ps.executeUpdate();
            System.out.println(n + " student row(s) updated.");
        } catch (SQLException e) {
            error(e);
        }
    }

    public void displayStudentsWithFeesAbove5000() {

        String sql = """
                SELECT s.student_id, s.full_name, s.email,
                       s.course, c.fee
                FROM students s
                INNER JOIN courses c
                ON s.course = c.course_name
                WHERE c.fee > ?
                ORDER BY c.fee DESC
                """;

        try (Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setBigDecimal(1, new java.math.BigDecimal("5000"));

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    System.out.println("Student ID: " + rs.getInt("student_id"));
                    System.out.println("Name: " + rs.getString("full_name"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Course: " + rs.getString("course"));
                    System.out.println("Fees: " + rs.getBigDecimal("fee"));
                    System.out.println("--------------------------------");
                }
            }

        } catch (SQLException e) {
            error(e);
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM students WHERE student_id=?";
        try (Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            System.out.println(ps.executeUpdate() + " student row(s) deleted.");
        } catch (SQLException e) {
            error(e);
        }
    }

    static void error(SQLException e) {
        System.out.println("SQL error: " + e.getMessage());
    }
}