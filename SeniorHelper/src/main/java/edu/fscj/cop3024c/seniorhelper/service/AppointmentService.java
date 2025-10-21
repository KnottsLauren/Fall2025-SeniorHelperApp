package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.enums.Role;
import edu.fscj.cop3024c.seniorhelper.repository.AppointmentRepository;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;

    private static final ZoneId Z = ZoneId.of("America/New_York");

    public AppointmentService(AppointmentRepository appointmentRepository,
                              UserRepository userRepository) {
        this.appointmentRepository = appointmentRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Appointment createAppointment(Appointment appointment) {
        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment createAppointmentForSenior(Integer seniorId, Appointment appointment) {
        User senior = userRepository.findById(seniorId)
                .orElseThrow(() -> new EntityNotFoundException("Senior not found: " + seniorId));
        if (senior.getRole() != Role.SENIOR) {
            throw new IllegalArgumentException("Target user is not SENIOR (id=" + seniorId + ")");
        }
        appointment.setSenior(senior);
        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment createAppointment(Appointment appointment, Integer seniorId) {
        return createAppointmentForSenior(seniorId, appointment);
    }

    public Appointment findById(Integer id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found: " + id));
    }

    @Transactional
    public Appointment updateAppointment(Integer id, Appointment updated) {
        Appointment appt = findById(id);
        appt.setTitle(updated.getTitle());
        appt.setNotes(updated.getNotes());
        appt.setLocation(updated.getLocation());
        appt.setStart(updated.getStart());
        appt.setEnd(updated.getEnd());
        return appointmentRepository.save(appt);
    }

    @Transactional
    public void deleteAppointment(Integer id) {
        Appointment appt = findById(id);
        appointmentRepository.delete(appt);
    }

    public List<Appointment> listBetween(LocalDate start, LocalDate end) {
        if (start == null || end == null) throw new IllegalArgumentException("start/end required");
        LocalDateTime s = start.atStartOfDay();
        LocalDateTime e = end.atTime(23, 59, 59);
        return appointmentRepository.findAppointmentsOverlapping(s, e);
    }

    public List<Appointment> listBetween(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null) throw new IllegalArgumentException("start/end required");
        return appointmentRepository.findAppointmentsOverlapping(start, end);
    }

    public List<Appointment> findBySenior(Integer seniorId) {
        return appointmentRepository.findBySeniorId(seniorId);
    }

    public List<Appointment> listWeek(LocalDate anchor) {
        LocalDate ref = (anchor == null) ? LocalDate.now(Z) : anchor;
        LocalDate startOfWeek = ref.with(TemporalAdjusters.previousOrSame(java.time.DayOfWeek.MONDAY));
        LocalDate endOfWeek = ref.with(TemporalAdjusters.nextOrSame(java.time.DayOfWeek.SUNDAY));
        return listBetween(startOfWeek, endOfWeek);
    }

    @Transactional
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

    public List<Appointment> findBySeniorId(Integer seniorId) {
        return findBySenior(seniorId);
    }

    @Transactional
    public Appointment create(Integer seniorId, Appointment body) {
        return createAppointmentForSenior(seniorId, body);
    }

    @Transactional
    public Appointment update(Integer appointmentId, Integer seniorId, Appointment body) {
        Appointment appt = findById(appointmentId);
        if (appt.getSenior() == null || appt.getSenior().getId() == null ||
                !appt.getSenior().getId().equals(seniorId)) {
            throw new IllegalArgumentException("Appointment does not belong to seniorId=" + seniorId);
        }
        return updateAppointment(appointmentId, body);
    }

    @Transactional
    public void delete(Integer appointmentId, Integer seniorId) {
        Appointment appt = findById(appointmentId);
        if (appt.getSenior() == null || appt.getSenior().getId() == null ||
                !appt.getSenior().getId().equals(seniorId)) {
            throw new IllegalArgumentException("Appointment does not belong to seniorId=" + seniorId);
        }
        deleteAppointment(appointmentId);
    }
}
