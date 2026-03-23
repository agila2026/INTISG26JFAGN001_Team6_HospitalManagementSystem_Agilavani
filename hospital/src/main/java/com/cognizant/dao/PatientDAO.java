package com.cognizant.dao;

import com.cognizant.model.Patient;
import com.cognizant.exception.DatabaseException;
import com.cognizant.util.DatabaseConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    public void addPatient(Patient patient) throws DatabaseException {
        String query = "INSERT INTO Patient (firstName, lastName, dateOfBirth, gender, email, phoneNumber, address, medicalHistory) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, patient.getFirstName());
            pstmt.setString(2, patient.getLastName());
            pstmt.setDate(3, Date.valueOf(patient.getDateOfBirth()));
            pstmt.setString(4, patient.getGender());
            pstmt.setString(5, patient.getEmail());
            pstmt.setString(6, patient.getPhoneNumber());
            pstmt.setString(7, patient.getAddress());
            pstmt.setString(8, patient.getMedicalHistory());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error adding patient: " + e.getMessage(), e);
        }
    }

    public Patient getPatientById(int patientId) throws DatabaseException {
        String query = "SELECT * FROM Patient WHERE patientId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, patientId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToPatient(rs);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving patient: " + e.getMessage(), e);
        }
        return null;
    }

    public List<Patient> getAllPatients() throws DatabaseException {
        List<Patient> patients = new ArrayList<>();
        String query = "SELECT * FROM Patient";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                patients.add(mapResultSetToPatient(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving patients: " + e.getMessage(), e);
        }
        return patients;
    }

    public void updatePatient(Patient patient) throws DatabaseException {
        String query = "UPDATE Patient SET firstName = ?, lastName = ?, dateOfBirth = ?, gender = ?, " +
                       "email = ?, phoneNumber = ?, address = ?, medicalHistory = ? WHERE patientId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, patient.getFirstName());
            pstmt.setString(2, patient.getLastName());
            pstmt.setDate(3, Date.valueOf(patient.getDateOfBirth()));
            pstmt.setString(4, patient.getGender());
            pstmt.setString(5, patient.getEmail());
            pstmt.setString(6, patient.getPhoneNumber());
            pstmt.setString(7, patient.getAddress());
            pstmt.setString(8, patient.getMedicalHistory());
            pstmt.setInt(9, patient.getPatientId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error updating patient: " + e.getMessage(), e);
        }
    }

    public void deletePatient(int patientId) throws DatabaseException {
        String query = "DELETE FROM Patient WHERE patientId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, patientId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error deleting patient: " + e.getMessage(), e);
        }
    }

    private Patient mapResultSetToPatient(ResultSet rs) throws SQLException {
        return new Patient(
            rs.getInt("patientId"),
            rs.getString("firstName"),
            rs.getString("lastName"),
            rs.getDate("dateOfBirth").toLocalDate(),
            rs.getString("gender"),
            rs.getString("email"),
            rs.getString("phoneNumber"),
            rs.getString("address"),
            rs.getString("medicalHistory")
        );
    }
}
