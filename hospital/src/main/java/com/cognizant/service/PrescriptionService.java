package com.cognizant.service;
import com.cognizant.dao.PrescriptionDAO;
import com.cognizant.exception.DatabaseException;
import com.cognizant.model.Prescription;

import java.util.List;

public class PrescriptionService {
	private final PrescriptionDAO prescriptionDAO = new PrescriptionDAO();

	public void createPrescription(Prescription prescription) throws DatabaseException {
		prescriptionDAO.addPrescription(prescription);
	}

	public Prescription getPrescriptionDetails(int prescriptionId) throws DatabaseException {
		return prescriptionDAO.getPrescriptionById(prescriptionId);
	}

	public List<Prescription> getAllPrescriptions() throws DatabaseException {
		return prescriptionDAO.getAllPrescriptions();
	}

	public List<Prescription> getPatientPrescriptions(int patientId) throws DatabaseException {
		return prescriptionDAO.getPrescriptionsByPatientId(patientId);
	}

	public void updatePrescription(Prescription prescription) throws DatabaseException {
		prescriptionDAO.updatePrescription(prescription);
	}

	public void removePrescription(int prescriptionId) throws DatabaseException {
		prescriptionDAO.deletePrescription(prescriptionId);
	}
}
