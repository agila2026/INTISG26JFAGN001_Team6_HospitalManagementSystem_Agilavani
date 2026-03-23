
CREATE DATABASE IF NOT EXISTS hospital_db;
USE hospital_db;


CREATE TABLE IF NOT EXISTS Patient (
    patientId INT AUTO_INCREMENT PRIMARY KEY,
    firstName VARCHAR(50) NOT NULL,
    lastName VARCHAR(50) NOT NULL,
    dateOfBirth DATE NOT NULL,
    gender VARCHAR(10) NOT NULL,
    email VARCHAR(100),
    phoneNumber VARCHAR(15) NOT NULL,
    address VARCHAR(255),
    medicalHistory LONGTEXT,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Doctor Table
CREATE TABLE IF NOT EXISTS Doctor (
    doctorId INT AUTO_INCREMENT PRIMARY KEY,
    firstName VARCHAR(50) NOT NULL,
    lastName VARCHAR(50) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phoneNumber VARCHAR(15) NOT NULL,
    licenseNumber VARCHAR(50) NOT NULL UNIQUE,
    consultationFee DECIMAL(10, 2) NOT NULL,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Appointment Table
CREATE TABLE IF NOT EXISTS Appointment (
    appointmentId INT AUTO_INCREMENT PRIMARY KEY,
    patientId INT NOT NULL,
    doctorId INT NOT NULL,
    appointmentDateTime DATETIME NOT NULL,
    status VARCHAR(50) NOT NULL DEFAULT 'Scheduled',
    reason VARCHAR(255),
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patientId) REFERENCES Patient(patientId) ON DELETE CASCADE,
    FOREIGN KEY (doctorId) REFERENCES Doctor(doctorId) ON DELETE CASCADE
);

-- Prescription Table
CREATE TABLE IF NOT EXISTS Prescription (
    prescriptionId INT AUTO_INCREMENT PRIMARY KEY,
    appointmentId INT NOT NULL,
    patientId INT NOT NULL,
    doctorId INT NOT NULL,
    medication VARCHAR(100) NOT NULL,
    dosage VARCHAR(100) NOT NULL,
    durationDays INT NOT NULL,
    instructions LONGTEXT,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (appointmentId) REFERENCES Appointment(appointmentId) ON DELETE CASCADE,
    FOREIGN KEY (patientId) REFERENCES Patient(patientId) ON DELETE CASCADE,
    FOREIGN KEY (doctorId) REFERENCES Doctor(doctorId) ON DELETE CASCADE
);

-- Billing Table
CREATE TABLE IF NOT EXISTS Billing (
    billingId INT AUTO_INCREMENT PRIMARY KEY,
    patientId INT NOT NULL,
    appointmentId INT NOT NULL,
    consultationFee DECIMAL(10, 2) NOT NULL,
    medicineCharge DECIMAL(10, 2) DEFAULT 0,
    otherCharges DECIMAL(10, 2) DEFAULT 0,
    totalAmount DECIMAL(10, 2) NOT NULL,
    paymentStatus VARCHAR(50) NOT NULL DEFAULT 'Pending',
    billDate DATE NOT NULL,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updatedAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patientId) REFERENCES Patient(patientId) ON DELETE CASCADE,
    FOREIGN KEY (appointmentId) REFERENCES Appointment(appointmentId) ON DELETE CASCADE
);

-- Create Indexes for better query performance
CREATE INDEX idx_patient_email ON Patient(email);
CREATE INDEX idx_patient_phone ON Patient(phoneNumber);
CREATE INDEX idx_doctor_specialization ON Doctor(specialization);
CREATE INDEX idx_doctor_license ON Doctor(licenseNumber);
CREATE INDEX idx_appointment_patient ON Appointment(patientId);
CREATE INDEX idx_appointment_doctor ON Appointment(doctorId);
CREATE INDEX idx_appointment_status ON Appointment(status);
CREATE INDEX idx_prescription_patient ON Prescription(patientId);
CREATE INDEX idx_prescription_doctor ON Prescription(doctorId);
CREATE INDEX idx_billing_patient ON Billing(patientId);
CREATE INDEX idx_billing_status ON Billing(paymentStatus);

show databases;
select * from Patient;