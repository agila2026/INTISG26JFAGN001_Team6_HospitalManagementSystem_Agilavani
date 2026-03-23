package com.cognizant;

import com.cognizant.model.*;
import com.cognizant.service.*;
import com.cognizant.exception.*;
import com.cognizant.util.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class App {
    private static Scanner scanner = new Scanner(System.in);
    private static PatientService patientService = new PatientService();
    private static DoctorService doctorService = new DoctorService();
    private static AppointmentService appointmentService = new AppointmentService();
    private static PrescriptionService prescriptionService = new PrescriptionService();
    private static BillingService billingService = new BillingService();

    public static void main(String[] args) {
        boolean running = true;
        
        ConsoleUI.displayHeader("HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("Welcome to the Hospital Management System!");
        
        while (running) {
            String[] mainOptions = {
                "Patient Management",
                "Doctor Management",
                "Appointment Management",
                "Prescription Management",
                "Billing Management",
                "Exit"
            };
            
            ConsoleUI.displayMenu(mainOptions);
            
            try {
                int choice = InputValidator.getValidInt(scanner, "");
                
                switch (choice) {
                    case 1:
                        patientManagementMenu();
                        break;
                    case 2:
                        doctorManagementMenu();
                        break;
                    case 3:
                        appointmentManagementMenu();
                        break;
                    case 4:
                        prescriptionManagementMenu();
                        break;
                    case 5:
                        billingManagementMenu();
                        break;
                    case 6:
                        running = false;
                        ConsoleUI.displaySuccess("Thank you for using Hospital Management System. Goodbye!");
                        break;
                    default:
                        ConsoleUI.displayError("Invalid choice. Please try again.");
                }
            } catch (InvalidInputException e) {
                ConsoleUI.displayError(e.getMessage());
            }
        }
        scanner.close();
    }

    private static void patientManagementMenu() {
        boolean subMenuRunning = true;
        
        while (subMenuRunning) {
            ConsoleUI.displayHeader("PATIENT MANAGEMENT");
            String[] options = {
                "Register New Patient",
                "View Patient Details",
                "View All Patients",
                "Update Patient Information",
                "Delete Patient",
                "Back to Main Menu"
            };
            
            ConsoleUI.displayMenu(options);
            
            try {
                int choice = InputValidator.getValidInt(scanner, "");
                
                switch (choice) {
                    case 1:
                        registerPatient();
                        break;
                    case 2:
                        viewPatientDetails();
                        break;
                    case 3:
                        viewAllPatients();
                        break;
                    case 4:
                        updatePatient();
                        break;
                    case 5:
                        deletePatient();
                        break;
                    case 6:
                        subMenuRunning = false;
                        break;
                    default:
                        ConsoleUI.displayError("Invalid choice. Please try again.");
                }
            } catch (InvalidInputException e) {
                ConsoleUI.displayError(e.getMessage());
            }
        }
    }

    private static void registerPatient() {
        try {
            ConsoleUI.displayHeader("REGISTER NEW PATIENT");
            
            String firstName = InputValidator.getValidString(scanner, "First Name: ", false);
            String lastName = InputValidator.getValidString(scanner, "Last Name: ", false);
            LocalDate dob = InputValidator.getValidDate(scanner, "Date of Birth");
            String gender = InputValidator.getValidString(scanner, "Gender (M/F/Other): ", false);
            String email = InputValidator.getValidString(scanner, "Email: ", false);
            String phone = InputValidator.getValidString(scanner, "Phone Number: ", false);
            String address = InputValidator.getValidString(scanner, "Address: ", false);
            String history = InputValidator.getValidString(scanner, "Medical History: ", true);
            
            Patient patient = new Patient(0, firstName, lastName, dob, gender, email, phone, address, history);
            patientService.registerPatient(patient);
            ConsoleUI.displaySuccess("Patient registered successfully!");
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewPatientDetails() {
        try {
            int patientId = InputValidator.getValidInt(scanner, "Enter Patient ID: ");
            Patient patient = patientService.getPatientDetails(patientId);
            
            ConsoleUI.displayHeader("PATIENT DETAILS");
            System.out.println(patient);
        } catch (DatabaseException | PatientNotFoundException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewAllPatients() {
        try {
            List<Patient> patients = patientService.getAllPatients();
            
            ConsoleUI.displayHeader("ALL PATIENTS");
            if (patients.isEmpty()) {
                ConsoleUI.displayMessage("No patients found.");
            } else {
                for (Patient patient : patients) {
                    System.out.println(patient);
                    ConsoleUI.displaySeparator();
                }
            }
        } catch (DatabaseException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void updatePatient() {
        try {
            int patientId = InputValidator.getValidInt(scanner, "Enter Patient ID: ");
            Patient patient = patientService.getPatientDetails(patientId);
            
            System.out.println("Current Details: " + patient);
            
            String firstName = InputValidator.getValidString(scanner, "New First Name (" + patient.getFirstName() + "): ", false);
            String lastName = InputValidator.getValidString(scanner, "New Last Name (" + patient.getLastName() + "): ", false);
            LocalDate dob = InputValidator.getValidDate(scanner, "New Date of Birth");
            String gender = InputValidator.getValidString(scanner, "New Gender (" + patient.getGender() + "): ", false);
            String email = InputValidator.getValidString(scanner, "New Email (" + patient.getEmail() + "): ", false);
            String phone = InputValidator.getValidString(scanner, "New Phone Number (" + patient.getPhoneNumber() + "): ", false);
            String address = InputValidator.getValidString(scanner, "New Address (" + patient.getAddress() + "): ", false);
            String history = InputValidator.getValidString(scanner, "New Medical History: ", true);
            
            patient.setFirstName(firstName);
            patient.setLastName(lastName);
            patient.setDateOfBirth(dob);
            patient.setGender(gender);
            patient.setEmail(email);
            patient.setPhoneNumber(phone);
            patient.setAddress(address);
            patient.setMedicalHistory(history);
            
            patientService.updatePatientInfo(patient);
            ConsoleUI.displaySuccess("Patient information updated successfully!");
        } catch (DatabaseException | PatientNotFoundException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void deletePatient() {
        try {
            int patientId = InputValidator.getValidInt(scanner, "Enter Patient ID to delete: ");
            patientService.removePatient(patientId);
            ConsoleUI.displaySuccess("Patient deleted successfully!");
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void doctorManagementMenu() {
        boolean subMenuRunning = true;
        
        while (subMenuRunning) {
            ConsoleUI.displayHeader("DOCTOR MANAGEMENT");
            String[] options = {
                "Register New Doctor",
                "View Doctor Details",
                "View All Doctors",
                "Search Doctors by Specialization",
                "Update Doctor Information",
                "Delete Doctor",
                "Back to Main Menu"
            };
            
            ConsoleUI.displayMenu(options);
            
            try {
                int choice = InputValidator.getValidInt(scanner, "");
                
                switch (choice) {
                    case 1:
                        registerDoctor();
                        break;
                    case 2:
                        viewDoctorDetails();
                        break;
                    case 3:
                        viewAllDoctors();
                        break;
                    case 4:
                        searchDoctorsBySpecialization();
                        break;
                    case 5:
                        updateDoctor();
                        break;
                    case 6:
                        deleteDoctor();
                        break;
                    case 7:
                        subMenuRunning = false;
                        break;
                    default:
                        ConsoleUI.displayError("Invalid choice. Please try again.");
                }
            } catch (InvalidInputException e) {
                ConsoleUI.displayError(e.getMessage());
            }
        }
    }

    private static void registerDoctor() {
        try {
            ConsoleUI.displayHeader("REGISTER NEW DOCTOR");
            
            String firstName = InputValidator.getValidString(scanner, "First Name: ", false);
            String lastName = InputValidator.getValidString(scanner, "Last Name: ", false);
            String specialization = InputValidator.getValidString(scanner, "Specialization: ", false);
            String email = InputValidator.getValidString(scanner, "Email: ", false);
            String phone = InputValidator.getValidString(scanner, "Phone Number: ", false);
            String license = InputValidator.getValidString(scanner, "License Number: ", false);
            double fee = InputValidator.getValidDouble(scanner, "Consultation Fee: ");
            
            Doctor doctor = new Doctor(0, firstName, lastName, specialization, email, phone, license, fee);
            doctorService.registerDoctor(doctor);
            ConsoleUI.displaySuccess("Doctor registered successfully!");
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewDoctorDetails() {
        try {
            int doctorId = InputValidator.getValidInt(scanner, "Enter Doctor ID: ");
            Doctor doctor = doctorService.getDoctorDetails(doctorId);
            
            ConsoleUI.displayHeader("DOCTOR DETAILS");
            System.out.println(doctor);
        } catch (DatabaseException | DoctorNotFoundException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewAllDoctors() {
        try {
            List<Doctor> doctors = doctorService.getAllDoctors();
            
            ConsoleUI.displayHeader("ALL DOCTORS");
            if (doctors.isEmpty()) {
                ConsoleUI.displayMessage("No doctors found.");
            } else {
                for (Doctor doctor : doctors) {
                    System.out.println(doctor);
                    ConsoleUI.displaySeparator();
                }
            }
        } catch (DatabaseException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void searchDoctorsBySpecialization() {
        try {
            String specialization = InputValidator.getValidString(scanner, "Enter Specialization: ", false);
            List<Doctor> doctors = doctorService.getDoctorsBySpecialization(specialization);
            
            ConsoleUI.displayHeader("DOCTORS - " + specialization.toUpperCase());
            if (doctors.isEmpty()) {
                ConsoleUI.displayMessage("No doctors found for this specialization.");
            } else {
                for (Doctor doctor : doctors) {
                    System.out.println(doctor);
                    ConsoleUI.displaySeparator();
                }
            }
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void updateDoctor() {
        try {
            int doctorId = InputValidator.getValidInt(scanner, "Enter Doctor ID: ");
            Doctor doctor = doctorService.getDoctorDetails(doctorId);
            
            System.out.println("Current Details: " + doctor);
            
            String firstName = InputValidator.getValidString(scanner, "New First Name (" + doctor.getFirstName() + "): ", false);
            String lastName = InputValidator.getValidString(scanner, "New Last Name (" + doctor.getLastName() + "): ", false);
            String specialization = InputValidator.getValidString(scanner, "New Specialization (" + doctor.getSpecialization() + "): ", false);
            String email = InputValidator.getValidString(scanner, "New Email (" + doctor.getEmail() + "): ", false);
            String phone = InputValidator.getValidString(scanner, "New Phone Number (" + doctor.getPhoneNumber() + "): ", false);
            String license = InputValidator.getValidString(scanner, "New License Number (" + doctor.getLicenseNumber() + "): ", false);
            double fee = InputValidator.getValidDouble(scanner, "New Consultation Fee: ");
            
            doctor.setFirstName(firstName);
            doctor.setLastName(lastName);
            doctor.setSpecialization(specialization);
            doctor.setEmail(email);
            doctor.setPhoneNumber(phone);
            doctor.setLicenseNumber(license);
            doctor.setConsultationFee(fee);
            
            doctorService.updateDoctorInfo(doctor);
            ConsoleUI.displaySuccess("Doctor information updated successfully!");
        } catch (DatabaseException | DoctorNotFoundException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void deleteDoctor() {
        try {
            int doctorId = InputValidator.getValidInt(scanner, "Enter Doctor ID to delete: ");
            doctorService.removeDoctor(doctorId);
            ConsoleUI.displaySuccess("Doctor deleted successfully!");
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void appointmentManagementMenu() {
        boolean subMenuRunning = true;
        
        while (subMenuRunning) {
            ConsoleUI.displayHeader("APPOINTMENT MANAGEMENT");
            String[] options = {
                "Book Appointment",
                "View Appointment Details",
                "View All Appointments",
                "View Patient Appointments",
                "View Doctor Appointments",
                "Update Appointment Status",
                "Cancel Appointment",
                "Back to Main Menu"
            };
            
            ConsoleUI.displayMenu(options);
            
            try {
                int choice = InputValidator.getValidInt(scanner, "");
                
                switch (choice) {
                    case 1:
                        bookAppointment();
                        break;
                    case 2:
                        viewAppointmentDetails();
                        break;
                    case 3:
                        viewAllAppointments();
                        break;
                    case 4:
                        viewPatientAppointments();
                        break;
                    case 5:
                        viewDoctorAppointments();
                        break;
                    case 6:
                        updateAppointmentStatus();
                        break;
                    case 7:
                        cancelAppointment();
                        break;
                    case 8:
                        subMenuRunning = false;
                        break;
                    default:
                        ConsoleUI.displayError("Invalid choice. Please try again.");
                }
            } catch (InvalidInputException e) {
                ConsoleUI.displayError(e.getMessage());
            }
        }
    }

    private static void bookAppointment() {
        try {
            ConsoleUI.displayHeader("BOOK APPOINTMENT");
            
            int patientId = InputValidator.getValidInt(scanner, "Enter Patient ID: ");
            int doctorId = InputValidator.getValidInt(scanner, "Enter Doctor ID: ");
            
            System.out.print("Enter Appointment Date and Time (yyyy-MM-dd HH:mm:ss): ");
            LocalDateTime appointmentTime = LocalDateTime.parse(
                scanner.nextLine().trim(),
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            );
            
            String reason = InputValidator.getValidString(scanner, "Reason for Appointment: ", false);
            
            Appointment appointment = new Appointment(0, patientId, doctorId, appointmentTime, "Scheduled", reason);
            appointmentService.bookAppointment(appointment);
            ConsoleUI.displaySuccess("Appointment booked successfully!");
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewAppointmentDetails() {
        try {
            int appointmentId = InputValidator.getValidInt(scanner, "Enter Appointment ID: ");
            Appointment appointment = appointmentService.getAppointmentDetails(appointmentId);
            
            ConsoleUI.displayHeader("APPOINTMENT DETAILS");
            System.out.println(appointment);
        } catch (DatabaseException | AppointmentNotFoundException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewAllAppointments() {
        try {
            List<Appointment> appointments = appointmentService.getAllAppointments();
            
            ConsoleUI.displayHeader("ALL APPOINTMENTS");
            if (appointments.isEmpty()) {
                ConsoleUI.displayMessage("No appointments found.");
            } else {
                for (Appointment appointment : appointments) {
                    System.out.println(appointment);
                    ConsoleUI.displaySeparator();
                }
            }
        } catch (DatabaseException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewPatientAppointments() {
        try {
            int patientId = InputValidator.getValidInt(scanner, "Enter Patient ID: ");
            List<Appointment> appointments = appointmentService.getPatientAppointments(patientId);
            
            ConsoleUI.displayHeader("PATIENT APPOINTMENTS");
            if (appointments.isEmpty()) {
                ConsoleUI.displayMessage("No appointments found for this patient.");
            } else {
                for (Appointment appointment : appointments) {
                    System.out.println(appointment);
                    ConsoleUI.displaySeparator();
                }
            }
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewDoctorAppointments() {
        try {
            int doctorId = InputValidator.getValidInt(scanner, "Enter Doctor ID: ");
            List<Appointment> appointments = appointmentService.getDoctorAppointments(doctorId);
            
            ConsoleUI.displayHeader("DOCTOR APPOINTMENTS");
            if (appointments.isEmpty()) {
                ConsoleUI.displayMessage("No appointments found for this doctor.");
            } else {
                for (Appointment appointment : appointments) {
                    System.out.println(appointment);
                    ConsoleUI.displaySeparator();
                }
            }
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void updateAppointmentStatus() {
        try {
            int appointmentId = InputValidator.getValidInt(scanner, "Enter Appointment ID: ");
            Appointment appointment = appointmentService.getAppointmentDetails(appointmentId);
            
            System.out.println("Current Status: " + appointment.getStatus());
            String newStatus = InputValidator.getValidString(scanner, "New Status (Scheduled/Completed/Cancelled): ", false);
            
            appointment.setStatus(newStatus);
            appointmentService.updateAppointmentStatus(appointment);
            ConsoleUI.displaySuccess("Appointment status updated successfully!");
        } catch (DatabaseException | AppointmentNotFoundException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void cancelAppointment() {
        try {
            int appointmentId = InputValidator.getValidInt(scanner, "Enter Appointment ID to cancel: ");
            appointmentService.cancelAppointment(appointmentId);
            ConsoleUI.displaySuccess("Appointment cancelled successfully!");
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void prescriptionManagementMenu() {
        boolean subMenuRunning = true;
        
        while (subMenuRunning) {
            ConsoleUI.displayHeader("PRESCRIPTION MANAGEMENT");
            String[] options = {
                "Create Prescription",
                "View Prescription Details",
                "View All Prescriptions",
                "View Patient Prescriptions",
                "Update Prescription",
                "Delete Prescription",
                "Back to Main Menu"
            };
            
            ConsoleUI.displayMenu(options);
            
            try {
                int choice = InputValidator.getValidInt(scanner, "");
                
                switch (choice) {
                    case 1:
                        createPrescription();
                        break;
                    case 2:
                        viewPrescriptionDetails();
                        break;
                    case 3:
                        viewAllPrescriptions();
                        break;
                    case 4:
                        viewPatientPrescriptions();
                        break;
                    case 5:
                        updatePrescription();
                        break;
                    case 6:
                        deletePrescription();
                        break;
                    case 7:
                        subMenuRunning = false;
                        break;
                    default:
                        ConsoleUI.displayError("Invalid choice. Please try again.");
                }
            } catch (InvalidInputException e) {
                ConsoleUI.displayError(e.getMessage());
            }
        }
    }

    private static void createPrescription() {
        try {
            ConsoleUI.displayHeader("CREATE PRESCRIPTION");
            
            int appointmentId = InputValidator.getValidInt(scanner, "Enter Appointment ID: ");
            int patientId = InputValidator.getValidInt(scanner, "Enter Patient ID: ");
            int doctorId = InputValidator.getValidInt(scanner, "Enter Doctor ID: ");
            String medication = InputValidator.getValidString(scanner, "Medication Name: ", false);
            String dosage = InputValidator.getValidString(scanner, "Dosage: ", false);
            int duration = InputValidator.getValidInt(scanner, "Duration (in days): ");
            String instructions = InputValidator.getValidString(scanner, "Instructions: ", true);
            
            Prescription prescription = new Prescription(0, appointmentId, patientId, doctorId, medication, dosage, duration, instructions);
            prescriptionService.createPrescription(prescription);
            ConsoleUI.displaySuccess("Prescription created successfully!");
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewPrescriptionDetails() {
        try {
            int prescriptionId = InputValidator.getValidInt(scanner, "Enter Prescription ID: ");
            Prescription prescription = prescriptionService.getPrescriptionDetails(prescriptionId);
            
            if (prescription != null) {
                ConsoleUI.displayHeader("PRESCRIPTION DETAILS");
                System.out.println(prescription);
            } else {
                ConsoleUI.displayError("Prescription not found.");
            }
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewAllPrescriptions() {
        try {
            List<Prescription> prescriptions = prescriptionService.getAllPrescriptions();
            
            ConsoleUI.displayHeader("ALL PRESCRIPTIONS");
            if (prescriptions.isEmpty()) {
                ConsoleUI.displayMessage("No prescriptions found.");
            } else {
                for (Prescription prescription : prescriptions) {
                    System.out.println(prescription);
                    ConsoleUI.displaySeparator();
                }
            }
        } catch (DatabaseException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewPatientPrescriptions() {
        try {
            int patientId = InputValidator.getValidInt(scanner, "Enter Patient ID: ");
            List<Prescription> prescriptions = prescriptionService.getPatientPrescriptions(patientId);
            
            ConsoleUI.displayHeader("PATIENT PRESCRIPTIONS");
            if (prescriptions.isEmpty()) {
                ConsoleUI.displayMessage("No prescriptions found for this patient.");
            } else {
                for (Prescription prescription : prescriptions) {
                    System.out.println(prescription);
                    ConsoleUI.displaySeparator();
                }
            }
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void updatePrescription() {
        try {
            int prescriptionId = InputValidator.getValidInt(scanner, "Enter Prescription ID: ");
            Prescription prescription = prescriptionService.getPrescriptionDetails(prescriptionId);
            
            if (prescription != null) {
                System.out.println("Current Details: " + prescription);
                
                String medication = InputValidator.getValidString(scanner, "New Medication Name: ", false);
                String dosage = InputValidator.getValidString(scanner, "New Dosage: ", false);
                int duration = InputValidator.getValidInt(scanner, "New Duration (in days): ");
                String instructions = InputValidator.getValidString(scanner, "New Instructions: ", true);
                
                prescription.setMedication(medication);
                prescription.setDosage(dosage);
                prescription.setDurationDays(duration);
                prescription.setInstructions(instructions);
                
                prescriptionService.updatePrescription(prescription);
                ConsoleUI.displaySuccess("Prescription updated successfully!");
            }
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void deletePrescription() {
        try {
            int prescriptionId = InputValidator.getValidInt(scanner, "Enter Prescription ID to delete: ");
            prescriptionService.removePrescription(prescriptionId);
            ConsoleUI.displaySuccess("Prescription deleted successfully!");
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void billingManagementMenu() {
        boolean subMenuRunning = true;
        
        while (subMenuRunning) {
            ConsoleUI.displayHeader("BILLING MANAGEMENT");
            String[] options = {
                "Generate Bill",
                "View Bill Details",
                "View All Bills",
                "View Patient Bills",
                "Update Payment Status",
                "Delete Bill",
                "Back to Main Menu"
            };
            
            ConsoleUI.displayMenu(options);
            
            try {
                int choice = InputValidator.getValidInt(scanner, "");
                
                switch (choice) {
                    case 1:
                        generateBill();
                        break;
                    case 2:
                        viewBillDetails();
                        break;
                    case 3:
                        viewAllBills();
                        break;
                    case 4:
                        viewPatientBills();
                        break;
                    case 5:
                        updatePaymentStatus();
                        break;
                    case 6:
                        deleteBill();
                        break;
                    case 7:
                        subMenuRunning = false;
                        break;
                    default:
                        ConsoleUI.displayError("Invalid choice. Please try again.");
                }
            } catch (InvalidInputException e) {
                ConsoleUI.displayError(e.getMessage());
            }
        }
    }

    private static void generateBill() {
        try {
            ConsoleUI.displayHeader("GENERATE BILL");
            
            int patientId = InputValidator.getValidInt(scanner, "Enter Patient ID: ");
            int appointmentId = InputValidator.getValidInt(scanner, "Enter Appointment ID: ");
            double consultationFee = InputValidator.getValidDouble(scanner, "Consultation Fee: ");
            double medicineCharge = InputValidator.getValidDouble(scanner, "Medicine Charge: ");
            double otherCharges = InputValidator.getValidDouble(scanner, "Other Charges: ");
            
            double totalAmount = consultationFee + medicineCharge + otherCharges;
            LocalDate billDate = LocalDate.now();
            
            Billing billing = new Billing(0, patientId, appointmentId, consultationFee, medicineCharge, otherCharges, totalAmount, "Pending", billDate);
            billingService.generateBill(billing);
            ConsoleUI.displaySuccess("Bill generated successfully! Total Amount: " + totalAmount);
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewBillDetails() {
        try {
            int billingId = InputValidator.getValidInt(scanner, "Enter Billing ID: ");
            Billing billing = billingService.getBillingDetails(billingId);
            
            if (billing != null) {
                ConsoleUI.displayHeader("BILL DETAILS");
                System.out.println(billing);
            } else {
                ConsoleUI.displayError("Bill not found.");
            }
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewAllBills() {
        try {
            List<Billing> billings = billingService.getAllBillings();
            
            ConsoleUI.displayHeader("ALL BILLS");
            if (billings.isEmpty()) {
                ConsoleUI.displayMessage("No bills found.");
            } else {
                for (Billing billing : billings) {
                    System.out.println(billing);
                    ConsoleUI.displaySeparator();
                }
            }
        } catch (DatabaseException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void viewPatientBills() {
        try {
            int patientId = InputValidator.getValidInt(scanner, "Enter Patient ID: ");
            List<Billing> billings = billingService.getPatientBillings(patientId);
            
            ConsoleUI.displayHeader("PATIENT BILLS");
            if (billings.isEmpty()) {
                ConsoleUI.displayMessage("No bills found for this patient.");
            } else {
                for (Billing billing : billings) {
                    System.out.println(billing);
                    ConsoleUI.displaySeparator();
                }
            }
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void updatePaymentStatus() {
        try {
            int billingId = InputValidator.getValidInt(scanner, "Enter Billing ID: ");
            Billing billing = billingService.getBillingDetails(billingId);
            
            if (billing != null) {
                System.out.println("Current Status: " + billing.getPaymentStatus());
                String newStatus = InputValidator.getValidString(scanner, "New Status (Pending/Paid/Cancelled): ", false);
                
                billing.setPaymentStatus(newStatus);
                billingService.updateBillingStatus(billing);
                ConsoleUI.displaySuccess("Payment status updated successfully!");
            }
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }

    private static void deleteBill() {
        try {
            int billingId = InputValidator.getValidInt(scanner, "Enter Billing ID to delete: ");
            billingService.removeBilling(billingId);
            ConsoleUI.displaySuccess("Bill deleted successfully!");
        } catch (DatabaseException | InvalidInputException e) {
            ConsoleUI.displayError(e.getMessage());
        }
    }
}
