package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import edu.fscj.cop3024c.seniorhelper.model.AppointmentDto;
import edu.fscj.cop3024c.seniorhelper.model.AppointmentMapper;
import edu.fscj.cop3024c.seniorhelper.service.AppointmentService;
import edu.fscj.cop3024c.seniorhelper.service.PermissionChecker;
import org.springframework.web.bind.annotation.*;
import edu.fscj.cop3024c.seniorhelper.service.AuthService;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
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

    private void requireManage(Integer requesterId, Integer seniorId) {
        if (!permissions.canManageAppointment(requesterId, seniorId)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.FORBIDDEN, "Not allowed");
        }
    }

    private void requireView(Integer requesterId, Integer seniorId) {
        if (!permissions.canViewSenior(requesterId, seniorId)) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.FORBIDDEN, "Not allowed");
        }
    }

    // ---------- LIST (token-based) ----------
    @GetMapping
    public List<AppointmentDto> list(
            @RequestParam Integer seniorId,
            @RequestHeader(AUTH_HEADER) String token
    ) {
        Integer requesterId = authService.requireUserByToken(token).getId();
        requireView(requesterId, seniorId);
        return appointments.findBySeniorId(seniorId)
                .stream()
                .map(AppointmentMapper::toDto)
                .collect(Collectors.toList());
    }

    // ---------- CREATE (token-based) ----------
    @PostMapping
    public AppointmentDto create(
            @RequestParam Integer seniorId,
            @RequestHeader(AUTH_HEADER) String token,
            @RequestBody AppointmentDto body
    ) {
        Integer requesterId = authService.requireUserByToken(token).getId();
        requireManage(requesterId, seniorId);
        var created = appointments.create(seniorId, dtoToEntityForCreate(body));
        return AppointmentMapper.toDto(created);
    }

    // ---------- UPDATE (token-based) ----------
    @PutMapping("/{appointmentId}")
    public AppointmentDto update(
            @PathVariable Integer appointmentId,
            @RequestParam Integer seniorId,
            @RequestHeader(AUTH_HEADER) String token,
            @RequestBody AppointmentDto body
    ) {
        Integer requesterId = authService.requireUserByToken(token).getId();
        requireManage(requesterId, seniorId);
        var updated = appointments.update(appointmentId, seniorId, dtoToEntityForUpdate(body));
        return AppointmentMapper.toDto(updated);
    }

    // ---------- DELETE (token-based) ----------
    @DeleteMapping("/{appointmentId}")
    @ResponseStatus(org.springframework.http.HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Integer appointmentId,
            @RequestParam Integer seniorId,
            @RequestHeader(AUTH_HEADER) String token
    ) {
        Integer requesterId = authService.requireUserByToken(token).getId();
        requireManage(requesterId, seniorId);
        appointments.delete(appointmentId, seniorId);
    }

    // ---------- Mapping helpers ----------
    private Appointment dtoToEntityForCreate(AppointmentDto dto) {
        var a = new Appointment();
        AppointmentMapper.copyUpdateFields(a, dto);
        // senior is set in the service to ensure the link is valid
        return a;
    }

    private Appointment dtoToEntityForUpdate(AppointmentDto dto) {
        var a = new Appointment();
        AppointmentMapper.copyUpdateFields(a, dto);
        return a;
    }
}
