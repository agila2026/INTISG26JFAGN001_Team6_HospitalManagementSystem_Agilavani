package com.cognizant.service;
import com.cognizant.dao.DoctorDAO;
import com.cognizant.exception.DatabaseException;
import com.cognizant.exception.DoctorNotFoundException;
import com.cognizant.model.Doctor;

import java.util.List;

public class DoctorService {
	private final DoctorDAO doctorDAO = new DoctorDAO();

	public void registerDoctor(Doctor doctor) throws DatabaseException {
		doctorDAO.addDoctor(doctor);
	}

	public Doctor getDoctorDetails(int doctorId) throws DatabaseException, DoctorNotFoundException {
		Doctor doctor = doctorDAO.getDoctorById(doctorId);
		if (doctor == null) {
			throw new DoctorNotFoundException("Doctor with ID " + doctorId + " not found");
		}
		return doctor;
	}

	public List<Doctor> getAllDoctors() throws DatabaseException {
		return doctorDAO.getAllDoctors();
	}

	public List<Doctor> getDoctorsBySpecialization(String specialization) throws DatabaseException {
		return doctorDAO.getDoctorsBySpecialization(specialization);
	}

	public void updateDoctorInfo(Doctor doctor) throws DatabaseException {
		doctorDAO.updateDoctor(doctor);
	}

	public void removeDoctor(int doctorId) throws DatabaseException {
		doctorDAO.deleteDoctor(doctorId);
	}
}
