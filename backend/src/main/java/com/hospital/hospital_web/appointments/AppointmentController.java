
package com.hospital.hospital_web.appointments;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    // Book a new appointment
    @PostMapping("/book")
    public Appointment bookAppointment(@RequestBody Appointment appointment) {
        return appointmentService.bookAppointment(appointment);
    }

    // View all appointments
    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    // Search appointment by Appointment ID
    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Integer id) {
        return appointmentService.getAppointmentById(id);
    }

    // Search appointments by Patient ID
    @GetMapping("/patient/{patientId}")
    public List<Appointment> getAppointmentsByPatientId(
            @PathVariable Integer patientId) {
        return appointmentService.getAppointmentsByPatientId(patientId);
    }

    // Cancel appointment
    @PutMapping("/cancel/{id}")
    public String cancelAppointment(@PathVariable Integer id) {

        boolean cancelled = appointmentService.cancelAppointment(id);

        if (cancelled) {
            return "Appointment cancelled successfully!";
        } else {
            return "Appointment not found!";
        }
    }
}
