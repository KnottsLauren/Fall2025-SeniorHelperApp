package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.model.AppointmentDto;
import edu.fscj.cop3024c.seniorhelper.model.AppointmentMapper;
import edu.fscj.cop3024c.seniorhelper.service.AppointmentService;
import edu.fscj.cop3024c.seniorhelper.service.PermissionChecker;
import org.springframework.web.bind.annotation.*;
import edu.fscj.cop3024c.seniorhelper.service.AuthService;
import java.util.List;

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
        var requester = authService.requireUserByToken(token);
        requirePermission(requester, seniorId);
        var created = appointments.create(seniorId, dtoToEntityForWrite(body));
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
        var requester = authService.requireUserByToken(token);
        requirePermission(requester, seniorId);
        var updated = appointments.update(appointmentId, seniorId, dtoToEntityForWrite(body));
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
        var requester = authService.requireUserByToken(token);
        requirePermission(requester, seniorId);
        appointments.delete(appointmentId, seniorId);
    }

    // ---------- Mapping helpers ----------
    private Appointment dtoToEntityForWrite(AppointmentDto dto) {
        var a = new Appointment();
        AppointmentMapper.copyUpdateFields(a, dto);
        return a;
    }
}
