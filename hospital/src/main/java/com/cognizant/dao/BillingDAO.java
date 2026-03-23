package com.cognizant.dao;

import com.cognizant.exception.DatabaseException;
import com.cognizant.model.Billing;
import com.cognizant.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BillingDAO {

    public void addBilling(Billing billing) throws DatabaseException {
        String query = "INSERT INTO Billing (patientId, appointmentId, consultationFee, medicineCharge, " +
                       "otherCharges, totalAmount, paymentStatus, billDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, billing.getPatientId());
            pstmt.setInt(2, billing.getAppointmentId());
            pstmt.setDouble(3, billing.getConsultationFee());
            pstmt.setDouble(4, billing.getMedicineCharge());
            pstmt.setDouble(5, billing.getOtherCharges());
            pstmt.setDouble(6, billing.getTotalAmount());
            pstmt.setString(7, billing.getPaymentStatus());
            pstmt.setDate(8, Date.valueOf(billing.getBillDate()));
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error adding billing: " + e.getMessage(), e);
        }
    }

    public Billing getBillingById(int billingId) throws DatabaseException {
        String query = "SELECT * FROM Billing WHERE billingId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, billingId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return mapResultSetToBilling(rs);
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving billing: " + e.getMessage(), e);
        }
        return null;
    }

    public List<Billing> getAllBillings() throws DatabaseException {
        List<Billing> billings = new ArrayList<>();
        String query = "SELECT * FROM Billing";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                billings.add(mapResultSetToBilling(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving billings: " + e.getMessage(), e);
        }
        return billings;
    }

    public List<Billing> getBillingsByPatientId(int patientId) throws DatabaseException {
        List<Billing> billings = new ArrayList<>();
        String query = "SELECT * FROM Billing WHERE patientId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, patientId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                billings.add(mapResultSetToBilling(rs));
            }
        } catch (SQLException e) {
            throw new DatabaseException("Error retrieving billings by patient: " + e.getMessage(), e);
        }
        return billings;
    }

    public void updateBilling(Billing billing) throws DatabaseException {
        String query = "UPDATE Billing SET patientId = ?, appointmentId = ?, consultationFee = ?, " +
                       "medicineCharge = ?, otherCharges = ?, totalAmount = ?, paymentStatus = ?, billDate = ? WHERE billingId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, billing.getPatientId());
            pstmt.setInt(2, billing.getAppointmentId());
            pstmt.setDouble(3, billing.getConsultationFee());
            pstmt.setDouble(4, billing.getMedicineCharge());
            pstmt.setDouble(5, billing.getOtherCharges());
            pstmt.setDouble(6, billing.getTotalAmount());
            pstmt.setString(7, billing.getPaymentStatus());
            pstmt.setDate(8, Date.valueOf(billing.getBillDate()));
            pstmt.setInt(9, billing.getBillingId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error updating billing: " + e.getMessage(), e);
        }
    }

    public void deleteBilling(int billingId) throws DatabaseException {
        String query = "DELETE FROM Billing WHERE billingId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, billingId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseException("Error deleting billing: " + e.getMessage(), e);
        }
    }

    private Billing mapResultSetToBilling(ResultSet rs) throws SQLException {
        return new Billing(
            rs.getInt("billingId"),
            rs.getInt("patientId"),
            rs.getInt("appointmentId"),
            rs.getDouble("consultationFee"),
            rs.getDouble("medicineCharge"),
            rs.getDouble("otherCharges"),
            rs.getDouble("totalAmount"),
            rs.getString("paymentStatus"),
            rs.getDate("billDate").toLocalDate()
        );
    }
}