package com.cognizant.dao;

import com.cognizant.model.Prescription;
import com.cognizant.exception.DatabaseException;
import com.cognizant.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionDAO {

    public void addPrescription(Prescription prescription) throws DatabaseException {
        String query = "INSERT INTO Prescription (appointmentId, patientId, doctorId, medication, dosage, durationDays, instructions) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, prescription.getAppointmentId());
            pstmt.setInt(2, prescription.getPatientId());
            pstmt.setInt(3, prescription.getDoctorId());
            pstmt.setString(4, prescription.getMedication());
            pstmt.setString(5, prescription.getDosage());
            pstmt.setInt(6, prescription.getDurationDays());
            pstmt.setString(7, prescription.getInstructions());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error adding prescription: " + e.getMessage(), e);
        }
    }

    public Prescription getPrescriptionById(int prescriptionId) throws DatabaseException {
        String query = "SELECT * FROM Prescription WHERE prescriptionId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, prescriptionId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToPrescription(rs);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving prescription: " + e.getMessage(), e);
        }
        return null;
    }

    public List<Prescription> getAllPrescriptions() throws DatabaseException {
        List<Prescription> prescriptions = new ArrayList<>();
        String query = "SELECT * FROM Prescription";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                prescriptions.add(mapResultSetToPrescription(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving prescriptions: " + e.getMessage(), e);
        }
        return prescriptions;
    }

    public List<Prescription> getPrescriptionsByPatientId(int patientId) throws DatabaseException {
        List<Prescription> prescriptions = new ArrayList<>();
        String query = "SELECT * FROM Prescription WHERE patientId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, patientId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                prescriptions.add(mapResultSetToPrescription(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving prescriptions by patient: " + e.getMessage(), e);
        }
        return prescriptions;
    }

    public void updatePrescription(Prescription prescription) throws DatabaseException {
        String query = "UPDATE Prescription SET appointmentId = ?, patientId = ?, doctorId = ?, " +
                       "medication = ?, dosage = ?, durationDays = ?, instructions = ? WHERE prescriptionId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, prescription.getAppointmentId());
            pstmt.setInt(2, prescription.getPatientId());
            pstmt.setInt(3, prescription.getDoctorId());
            pstmt.setString(4, prescription.getMedication());
            pstmt.setString(5, prescription.getDosage());
            pstmt.setInt(6, prescription.getDurationDays());
            pstmt.setString(7, prescription.getInstructions());
            pstmt.setInt(8, prescription.getPrescriptionId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error updating prescription: " + e.getMessage(), e);
        }
    }

    public void deletePrescription(int prescriptionId) throws DatabaseException {
        String query = "DELETE FROM Prescription WHERE prescriptionId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, prescriptionId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error deleting prescription: " + e.getMessage(), e);
        }
    }

    private Prescription mapResultSetToPrescription(ResultSet rs) throws SQLException {
        return new Prescription(
            rs.getInt("prescriptionId"),
            rs.getInt("appointmentId"),
            rs.getInt("patientId"),
            rs.getInt("doctorId"),
            rs.getString("medication"),
            rs.getString("dosage"),
            rs.getInt("durationDays"),
            rs.getString("instructions")
        );
    }
}
