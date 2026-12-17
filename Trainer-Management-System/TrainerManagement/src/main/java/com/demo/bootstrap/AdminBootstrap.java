
package com.demo.bootstrap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.demo.util.DBConnection;

public class AdminBootstrap {

    public static void main(String[] args) {

        String name = "Portal Admin";
        String email = "admin@portal.com";
        String password = "Admin@123";
        String skills = "Administration";
        int experience = 5;
        String contactNumber = "9999999999";
        String qualification = "ADMIN";
        String role = "ADMIN";

        String checkSql = "select trainerId from trainer where email=?";

        String insertSql = "insert into trainer "
                + "(trainerName,email,technicalSkills,experience,contactNumber,qualification,password,role) "
                + "values(?,?,?,?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection()) {

            try (PreparedStatement checkPs = conn.prepareStatement(checkSql)) {

                checkPs.setString(1, email);

                try (ResultSet rs = checkPs.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("Admin already exists!");
                        return;
                    }
                }
            }

            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, skills);
                ps.setInt(4, experience);
                ps.setString(5, contactNumber);
                ps.setString(6, qualification);
                ps.setString(7, password);
                ps.setString(8, role);

                int result = ps.executeUpdate();

                if (result > 0) {
                    System.out.println("Admin created successfully!");
                    System.out.println("Admin Email: " + email);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
