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
import org.springframework.web.bind.annotation.*;
import edu.fscj.cop3024c.seniorhelper.service.AuthService;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentController.class);
    private static final String AUTH_HEADER = "X-AUTH-TOKEN";
    private final AppointmentService appointments;
    private final PermissionChecker permissions;
    private final AuthService authService;

    public AppointmentController(AppointmentService appointments,
                                 PermissionChecker permissions,
                                 AuthService authService) {
        this.appointments = appointments;
        this.permissions = permissions;
        this.authService = authService;
    }

    private void requirePermission(User requester, Integer seniorId) {
        if (!permissions.hasPermission(requester, seniorId)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.FORBIDDEN, "User does not have permission");
        }
    }

    // ---------- LIST (token-based) ----------
    @GetMapping
    public List<AppointmentDto> list(
            @RequestParam Integer seniorId,
            @RequestHeader(AUTH_HEADER) String token
    ) {
        var requester = authService.requireUserByToken(token);
        requirePermission(requester, seniorId);
        return appointments.findBySeniorId(seniorId)
                .stream()
                .map(AppointmentMapper::toDto)
                .toList();
    }

    // ---------- CREATE (token-based) ----------
    @PostMapping
    public AppointmentDto create(
            @RequestParam Integer seniorId,
            @RequestHeader(AUTH_HEADER) String token,
            @RequestBody AppointmentDto body
    ) {
        Profiler profiler = new Profiler("createAppointment");
        profiler.start("Create Appointment");
        try {
            var requester = authService.requireUserByToken(token);
            requirePermission(requester, seniorId);
            var created = appointments.create(seniorId, dtoToEntityForWrite(body));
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

    // ---------- UPDATE (token-based) ----------
    @PutMapping("/{appointmentId}")
    public AppointmentDto update(
            @PathVariable Integer appointmentId,
            @RequestParam Integer seniorId,
            @RequestHeader(AUTH_HEADER) String token,
            @RequestBody AppointmentDto body
    ) {
        Profiler profiler = new Profiler("createAppointment");
        profiler.start("Update Appointment");
    try{
        var requester = authService.requireUserByToken(token);
        requirePermission(requester, seniorId);
        var updated = appointments.update(appointmentId, seniorId, dtoToEntityForWrite(body));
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

    // ---------- DELETE (token-based) ----------
    @DeleteMapping("/{appointmentId}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Integer appointmentId,
            @RequestParam Integer seniorId,
            @RequestHeader(AUTH_HEADER) String token
    ) {
        Profiler profiler = new Profiler("deleteAppointment");
        profiler.start("Delete Appointment");
    try{
        var requester = authService.requireUserByToken(token);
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
        var a = new Appointment();
        AppointmentMapper.copyUpdateFields(a, dto);
        return a;
    }
}
