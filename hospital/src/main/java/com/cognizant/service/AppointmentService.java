package com.cognizant.service;

import com.cognizant.model.Appointment;
import com.cognizant.dao.AppointmentDAO;
import com.cognizant.exception.DatabaseException;
import com.cognizant.exception.AppointmentNotFoundException;
import java.util.List;

public class AppointmentService {
    private AppointmentDAO appointmentDAO = new AppointmentDAO();

    public void bookAppointment(Appointment appointment) throws DatabaseException {
        appointmentDAO.addAppointment(appointment);
    }

    public Appointment getAppointmentDetails(int appointmentId) throws DatabaseException, AppointmentNotFoundException {
        Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
        if (appointment == null) {
            throw new AppointmentNotFoundException("Appointment with ID " + appointmentId + " not found");
        }
        return appointment;
    }

    public List<Appointment> getAllAppointments() throws DatabaseException {
        return appointmentDAO.getAllAppointments();
    }

    public List<Appointment> getPatientAppointments(int patientId) throws DatabaseException {
        return appointmentDAO.getAppointmentsByPatientId(patientId);
    }

    public List<Appointment> getDoctorAppointments(int doctorId) throws DatabaseException {
        return appointmentDAO.getAppointmentsByDoctorId(doctorId);
    }

    public void updateAppointmentStatus(Appointment appointment) throws DatabaseException {
        appointmentDAO.updateAppointment(appointment);
    }

    public void cancelAppointment(int appointmentId) throws DatabaseException {
        appointmentDAO.deleteAppointment(appointmentId);
    }
}
