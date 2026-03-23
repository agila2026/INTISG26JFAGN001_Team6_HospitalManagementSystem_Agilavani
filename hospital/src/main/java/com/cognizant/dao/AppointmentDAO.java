package com.cognizant.dao;
import com.cognizant.exception.DatabaseException;
import com.cognizant.model.Appointment;
import com.cognizant.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    public void addAppointment(Appointment appointment) throws DatabaseException {
        String query = "INSERT INTO Appointment (patientId, doctorId, appointmentDateTime, status, reason) " +
                       "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, appointment.getPatientId());
            pstmt.setInt(2, appointment.getDoctorId());
            pstmt.setTimestamp(3, Timestamp.valueOf(appointment.getAppointmentDateTime()));
            pstmt.setString(4, appointment.getStatus());
            pstmt.setString(5, appointment.getReason());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error adding appointment: " + e.getMessage(), e);
        }
    }

    public Appointment getAppointmentById(int appointmentId) throws DatabaseException {
        String query = "SELECT * FROM Appointment WHERE appointmentId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, appointmentId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToAppointment(rs);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving appointment: " + e.getMessage(), e);
        }
        return null;
    }

    public List<Appointment> getAllAppointments() throws DatabaseException {
        List<Appointment> appointments = new ArrayList<>();
        String query = "SELECT * FROM Appointment";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                appointments.add(mapResultSetToAppointment(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving appointments: " + e.getMessage(), e);
        }
        return appointments;
    }

    public List<Appointment> getAppointmentsByPatientId(int patientId) throws DatabaseException {
        List<Appointment> appointments = new ArrayList<>();
        String query = "SELECT * FROM Appointment WHERE patientId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, patientId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                appointments.add(mapResultSetToAppointment(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving appointments by patient: " + e.getMessage(), e);
        }
        return appointments;
    }

    public List<Appointment> getAppointmentsByDoctorId(int doctorId) throws DatabaseException {
        List<Appointment> appointments = new ArrayList<>();
        String query = "SELECT * FROM Appointment WHERE doctorId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, doctorId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                appointments.add(mapResultSetToAppointment(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving appointments by doctor: " + e.getMessage(), e);
        }
        return appointments;
    }

    public void updateAppointment(Appointment appointment) throws DatabaseException {
        String query = "UPDATE Appointment SET patientId = ?, doctorId = ?, appointmentDateTime = ?, " +
                       "status = ?, reason = ? WHERE appointmentId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, appointment.getPatientId());
            pstmt.setInt(2, appointment.getDoctorId());
            pstmt.setTimestamp(3, Timestamp.valueOf(appointment.getAppointmentDateTime()));
            pstmt.setString(4, appointment.getStatus());
            pstmt.setString(5, appointment.getReason());
            pstmt.setInt(6, appointment.getAppointmentId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error updating appointment: " + e.getMessage(), e);
        }
    }

    public void deleteAppointment(int appointmentId) throws DatabaseException {
        String query = "DELETE FROM Appointment WHERE appointmentId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, appointmentId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error deleting appointment: " + e.getMessage(), e);
        }
    }

    private Appointment mapResultSetToAppointment(ResultSet rs) throws SQLException {
        return new Appointment(
            rs.getInt("appointmentId"),
            rs.getInt("patientId"),
            rs.getInt("doctorId"),
            rs.getTimestamp("appointmentDateTime").toLocalDateTime(),
            rs.getString("status"),
            rs.getString("reason")
        );
    }
}