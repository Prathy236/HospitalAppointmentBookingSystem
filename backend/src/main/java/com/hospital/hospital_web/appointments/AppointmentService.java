
package com.hospital.hospital_web.appointments;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public Appointment bookAppointment(Appointment appointment) {
        appointment.setAppointmentId(null);
        appointment.setStatus("BOOKED");

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment getAppointmentById(Integer id) {
        return appointmentRepository.findById(id).orElse(null);
    }

    public List<Appointment> getAppointmentsByPatientId(Integer patientId) {
        return appointmentRepository.findByPatientId(patientId);
    }

    public boolean cancelAppointment(Integer id) {
        Appointment appointment = getAppointmentById(id);

        if (appointment == null) {
            return false;
        }

        appointment.setStatus("CANCELLED");

        appointmentRepository.save(appointment);

        return true;
    }
}
