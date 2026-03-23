package com.cognizant.service;

import com.cognizant.model.Patient;
import com.cognizant.dao.PatientDAO;
import com.cognizant.exception.DatabaseException;
import com.cognizant.exception.PatientNotFoundException;
import java.util.List;

public class PatientService {
    private PatientDAO patientDAO = new PatientDAO();

    public void registerPatient(Patient patient) throws DatabaseException {
        patientDAO.addPatient(patient);
    }

    public Patient getPatientDetails(int patientId) throws DatabaseException, PatientNotFoundException {
        Patient patient = patientDAO.getPatientById(patientId);
        if (patient == null) {
            throw new PatientNotFoundException("Patient with ID " + patientId + " not found");
        }
        return patient;
    }

    public List<Patient> getAllPatients() throws DatabaseException {
        return patientDAO.getAllPatients();
    }

    public void updatePatientInfo(Patient patient) throws DatabaseException {
        patientDAO.updatePatient(patient);
    }

    public void removePatient(int patientId) throws DatabaseException {
        patientDAO.deletePatient(patientId);
    }
}
