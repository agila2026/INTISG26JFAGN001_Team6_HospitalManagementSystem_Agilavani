package com.cognizant.model;

import java.time.LocalDate;

public class Billing {
    private int billingId;
    private int patientId;
    private int appointmentId;
    private double consultationFee;
    private double medicineCharge;
    private double otherCharges;
    private double totalAmount;
    private String paymentStatus;
    private LocalDate billDate;

    public Billing() {
    }

    public Billing(int billingId, int patientId, int appointmentId, double consultationFee,
                   double medicineCharge, double otherCharges, double totalAmount,
                   String paymentStatus, LocalDate billDate) {
        this.billingId = billingId;
        this.patientId = patientId;
        this.appointmentId = appointmentId;
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
        this.otherCharges = otherCharges;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.billDate = billDate;
    }

    public int getBillingId() {
        return billingId;
    }

    public void setBillingId(int billingId) {
        this.billingId = billingId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public double getMedicineCharge() {
        return medicineCharge;
    }

    public void setMedicineCharge(double medicineCharge) {
        this.medicineCharge = medicineCharge;
    }

    public double getOtherCharges() {
        return otherCharges;
    }

    public void setOtherCharges(double otherCharges) {
        this.otherCharges = otherCharges;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDate getBillDate() {
        return billDate;
    }

    public void setBillDate(LocalDate billDate) {
        this.billDate = billDate;
    }

    @Override
    public String toString() {
        return "Billing{" +
                "billingId=" + billingId +
                ", patientId=" + patientId +
                ", appointmentId=" + appointmentId +
                ", consultationFee=" + consultationFee +
                ", medicineCharge=" + medicineCharge +
                ", otherCharges=" + otherCharges +
                ", totalAmount=" + totalAmount +
                ", paymentStatus='" + paymentStatus + '\'' +
                ", billDate=" + billDate +
                '}';
    }
}
