package com.cognizant.dao;

import com.cognizant.model.Doctor;
import com.cognizant.exception.DatabaseException;
import com.cognizant.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    public void addDoctor(Doctor doctor) throws DatabaseException {
        String query = "INSERT INTO Doctor (firstName, lastName, specialization, email, phoneNumber, licenseNumber, consultationFee) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, doctor.getFirstName());
            pstmt.setString(2, doctor.getLastName());
            pstmt.setString(3, doctor.getSpecialization());
            pstmt.setString(4, doctor.getEmail());
            pstmt.setString(5, doctor.getPhoneNumber());
            pstmt.setString(6, doctor.getLicenseNumber());
            pstmt.setDouble(7, doctor.getConsultationFee());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error adding doctor: " + e.getMessage(), e);
        }
    }

    public Doctor getDoctorById(int doctorId) throws DatabaseException {
        String query = "SELECT * FROM Doctor WHERE doctorId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, doctorId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToDoctor(rs);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving doctor: " + e.getMessage(), e);
        }
        return null;
    }

    public List<Doctor> getAllDoctors() throws DatabaseException {
        List<Doctor> doctors = new ArrayList<>();
        String query = "SELECT * FROM Doctor";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                doctors.add(mapResultSetToDoctor(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving doctors: " + e.getMessage(), e);
        }
        return doctors;
    }

    public List<Doctor> getDoctorsBySpecialization(String specialization) throws DatabaseException {
        List<Doctor> doctors = new ArrayList<>();
        String query = "SELECT * FROM Doctor WHERE specialization = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, specialization);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                doctors.add(mapResultSetToDoctor(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving doctors by specialization: " + e.getMessage(), e);
        }
        return doctors;
    }

    public void updateDoctor(Doctor doctor) throws DatabaseException {
        String query = "UPDATE Doctor SET firstName = ?, lastName = ?, specialization = ?, email = ?, " +
                       "phoneNumber = ?, licenseNumber = ?, consultationFee = ? WHERE doctorId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, doctor.getFirstName());
            pstmt.setString(2, doctor.getLastName());
            pstmt.setString(3, doctor.getSpecialization());
            pstmt.setString(4, doctor.getEmail());
            pstmt.setString(5, doctor.getPhoneNumber());
            pstmt.setString(6, doctor.getLicenseNumber());
            pstmt.setDouble(7, doctor.getConsultationFee());
            pstmt.setInt(8, doctor.getDoctorId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error updating doctor: " + e.getMessage(), e);
        }
    }

    public void deleteDoctor(int doctorId) throws DatabaseException {
        String query = "DELETE FROM Doctor WHERE doctorId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, doctorId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error deleting doctor: " + e.getMessage(), e);
        }
    }

    private Doctor mapResultSetToDoctor(ResultSet rs) throws SQLException {
        return new Doctor(
            rs.getInt("doctorId"),
            rs.getString("firstName"),
            rs.getString("lastName"),
            rs.getString("specialization"),
            rs.getString("email"),
            rs.getString("phoneNumber"),
            rs.getString("licenseNumber"),
            rs.getDouble("consultationFee")
        );
    }
}
