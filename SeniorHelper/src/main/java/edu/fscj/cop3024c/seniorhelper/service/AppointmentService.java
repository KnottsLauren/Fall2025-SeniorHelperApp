package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import edu.fscj.cop3024c.seniorhelper.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private static final ZoneId Z = ZoneId.of("America/New_York");

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    /** Create a new appointment in the DB */
    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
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
