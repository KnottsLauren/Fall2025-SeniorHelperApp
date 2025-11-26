package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.model.AppointmentDto;
import edu.fscj.cop3024c.seniorhelper.model.AppointmentMapper;
import edu.fscj.cop3024c.seniorhelper.service.AppointmentService;
import edu.fscj.cop3024c.seniorhelper.service.PermissionChecker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.profiler.Profiler;
import org.slf4j.profiler.TimeInstrument;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentController.class);
    private final AppointmentService appointments;
    private final PermissionChecker permissions;

    public AppointmentController(AppointmentService appointments, PermissionChecker permissions) {
        this.appointments = appointments;
        this.permissions = permissions;
    }

    // Get the authenticated domain User (set by TokenAuthFilter).
    private User currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return null;
        Object details = auth.getDetails();
        if (details instanceof User u) return u;
        return null;
    }

    private void requirePermission(User requester, Integer seniorId) {
        if (!permissions.hasPermission(requester, seniorId)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.FORBIDDEN, "User does not have permission");
        }
    }

    // ---------- LIST ----------
    @GetMapping
    public List<AppointmentDto> list(@RequestParam Integer seniorId) {
        User requester = currentUser();
        requirePermission(requester, seniorId);
        return appointments.findBySeniorId(seniorId);
    }

    // ---------- CREATE ----------
    @PostMapping
    public AppointmentDto create(@RequestParam Integer seniorId,
                                 @RequestBody AppointmentDto body) {
        Profiler profiler = new Profiler("createAppointment");
        profiler.start("Create Appointment");
        try {
            User requester = currentUser();
            requirePermission(requester, seniorId);
            Appointment created = appointments.create(seniorId, dtoToEntityForWrite(body));
            logger.info("Appointment created successfully: {}", created.getId());
            return AppointmentMapper.toDto(created);
        } catch (Exception e) {
            logger.error("Error while creating appointment {}", e.getMessage());
            throw e;
        } finally {
            TimeInstrument ti = profiler.stop();
            ti.print();
        }
    }

    // ---------- UPDATE ----------
    @PutMapping("/{appointmentId}")
    public AppointmentDto update(@PathVariable Integer appointmentId,
                                 @RequestParam Integer seniorId,
                                 @RequestBody AppointmentDto body) {
        Profiler profiler = new Profiler("updateAppointment");
        profiler.start("Update Appointment");
        try {
            User requester = currentUser();
            requirePermission(requester, seniorId);
            Appointment updated = appointments.update(appointmentId, seniorId, dtoToEntityForWrite(body));
            logger.info("Appointment updated successfully: {}", updated.getId());
            return AppointmentMapper.toDto(updated);
        } catch (Exception e) {
            logger.error("Error while updating appointment {}", e.getMessage());
            throw e;
        } finally {
            TimeInstrument ti = profiler.stop();
            ti.print();
        }
    }

    // ---------- DELETE ----------
    @DeleteMapping("/{appointmentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer appointmentId,
                       @RequestParam Integer seniorId) {
        Profiler profiler = new Profiler("deleteAppointment");
        profiler.start("Delete Appointment");
        try {
            User requester = currentUser();
            requirePermission(requester, seniorId);
            appointments.delete(appointmentId, seniorId);
            logger.info("Appointment deleted successfully: {}", appointmentId);
        } catch (Exception e) {
            logger.error("Error while deleting appointment {}", e.getMessage());
            throw e;
        } finally {
            TimeInstrument ti = profiler.stop();
            ti.print();
        }
    }

    // ---------- Mapping helpers ----------
    private Appointment dtoToEntityForWrite(AppointmentDto dto) {
        Appointment a = new Appointment();
        AppointmentMapper.copyUpdateFields(a, dto);
        return a;
    }
}
