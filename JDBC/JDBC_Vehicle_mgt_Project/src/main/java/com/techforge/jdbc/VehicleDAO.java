package com.techforge.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;

public class VehicleDAO {

    public void displayAll() {

        String sql = "SELECT vehicle_id, brand, total_chalans, challan_no, challan_category, amount, owner_name, owner_mobile "
                +
                "FROM vehicle ORDER BY vehicle_id";

        try (Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("Vehicle ID: " + rs.getInt("vehicle_id"));
                System.out.println("Brand Name: " + rs.getString("brand"));
                System.out.println("Total Challan: " + rs.getString("total_chalans"));
                System.out.println("Challan Number: " + rs.getString("challan_no"));
                System.out.println("Challan Category: " + rs.getString("challan_category"));
                System.out.println("Amount: " + rs.getBigDecimal("amount"));
                System.out.println("Owner Name: " + rs.getString("owner_name"));
                System.out.println("Owner Mobile: " + rs.getString("owner_mobile"));

                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public void add(int id, String brand, BigDecimal total_chalans, int challan_no, String challan_category,
            BigDecimal amount,
            String owner_name, BigDecimal owner_mobile) {
        String sql = "INSERT INTO vehicle " +
                "(vehicle_id, brand, total_chalans, challan_no, challan_category, amount, owner_name, owner_mobile) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, brand);
            ps.setBigDecimal(3, total_chalans);
            ps.setInt(4, challan_no);
            ps.setString(5, challan_category);
            ps.setBigDecimal(6, amount);
            ps.setString(7, owner_name);
            ps.setBigDecimal(8, owner_mobile);

            System.out.println(ps.executeUpdate() + " vehicle row(s) inserted.");

        } catch (SQLException e) {
            System.out.println("Error occurred while adding vehicle: " + e.getMessage());
        }

    }

    public void updateVehicle(int id, String brand, BigDecimal total_chalans, int challan_no, String challan_category,
            BigDecimal amount,
            String owner_name, BigDecimal owner_mobile) {
        String sql = "UPDATE vehicle SET brand=?, total_chalans=?, challan_no=?, challan_category=?, amount=?, owner_name=?, owner_mobile=? WHERE vehicle_id=?";
        try (Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, brand);
            ps.setInt(2, id);
            ps.setBigDecimal(3, total_chalans);
            ps.setInt(4, challan_no);
            ps.setString(5, challan_category);
            ps.setBigDecimal(6, amount);
            ps.setString(7, owner_name);
            ps.setBigDecimal(8, owner_mobile);

            int n = ps.executeUpdate();
            System.out.println(n + " vehicle row(s) updated.");
        } catch (SQLException e) {
            System.out.println("Error occurred while updating vehicle: " + e.getMessage());
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM vehicle WHERE vehicle_id=?";
        try (Connection c = DBConnection.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            int n = ps.executeUpdate();
            System.out.println(n + " vehicle row(s) deleted.");
        } catch (SQLException e) {
            System.out.println("Error occurred while deleting vehicle: " + e.getMessage());
        }
    }

}
