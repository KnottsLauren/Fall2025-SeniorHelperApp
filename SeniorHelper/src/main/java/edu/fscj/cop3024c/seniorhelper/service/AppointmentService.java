package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import edu.fscj.cop3024c.seniorhelper.repository.AppointmentRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private static final ZoneId Z = ZoneId.of("America/New_York");


    private final UserRepository userRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              UserRepository userRepository) {

        this.appointmentRepository = appointmentRepository;

        this.userRepository = userRepository;
    }

    /** Create a new appointment in the DB */
    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    /**Create with explicit owner*/
    public Appointment createAppointment(Appointment appointment, Integer seniorId) {
        User senior = userRepository.findById(seniorId)
                .orElseThrow(() -> new EntityNotFoundException("Senior not found"));
        appointment.setSenior(senior);
        return appointmentRepository.save(appointment);
    }

    /** Read one*/
    public Appointment findById(Integer id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found"));
    }

    /** Update */
    public Appointment updateAppointment(Integer id, Appointment updated) {
        Appointment appt = appointmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found"));

        appt.setTitle(updated.getTitle());
        appt.setNotes(updated.getNotes());
        appt.setLocation(updated.getLocation());
        appt.setStart(updated.getStart());
        appt.setEnd(updated.getEnd());

        return appointmentRepository.save(appt);
    }

    /** Delete*/
    public void deleteAppointment(Integer id) {
        Appointment appt = appointmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found"));
        appointmentRepository.delete(appt);
    }

    /** Return appointments overlapping the given date range */
    public List<Appointment> listBetween(LocalDate start, LocalDate end) {
        LocalDateTime startOfDay = start.atStartOfDay();
        LocalDateTime endOfDay = end.atTime(23, 59, 59);
        return appointmentRepository.findAppointmentsOverlapping(startOfDay, endOfDay);
    }

    /** Return appointments for the week (Mon-Sun) of the given date */
    public List<Appointment> listWeek(LocalDate anchor) {
        LocalDate ref = (anchor == null) ? LocalDate.now(Z) : anchor;
        LocalDate startOfWeek = ref.with(java.time.temporal.TemporalAdjusters.previousOrSame(java.time.DayOfWeek.MONDAY));
        LocalDate endOfWeek = ref.with(java.time.temporal.TemporalAdjusters.nextOrSame(java.time.DayOfWeek.SUNDAY));
        return listBetween(startOfWeek, endOfWeek);
    }

    /**List all appointments owned by a specific senior*/
    public List<Appointment> findBySenior(Integer seniorId) {
        return appointmentRepository.findBySeniorId(seniorId);
    }

    /** Optional: populate sample appointments if DB is empty */
    public void initSamples() {
        LocalDate today = LocalDate.now(Z);
        if (appointmentRepository.count() == 0) {
            appointmentRepository.save(new Appointment(
                    "Doctor appt", "Bring insurance card",
                    today.atTime(9, 30), today.atTime(10, 15), "Mayo"));
            appointmentRepository.save(new Appointment(
                    "Pharmacy pickup", "Meds refill",
                    today.plusDays(1).atTime(16, 0), today.plusDays(1).atTime(16, 15), "CVS"));
            appointmentRepository.save(new Appointment(
                    "Grandkids call", "FaceTime",
                    today.plusDays(3).atTime(19, 0), today.plusDays(3).atTime(19, 30), "Home"));
        }
    }
}
