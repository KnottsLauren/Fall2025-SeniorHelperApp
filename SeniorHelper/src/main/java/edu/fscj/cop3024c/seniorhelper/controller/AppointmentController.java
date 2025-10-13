package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import edu.fscj.cop3024c.seniorhelper.model.AppointmentDto;
import edu.fscj.cop3024c.seniorhelper.model.AppointmentMapper;
import edu.fscj.cop3024c.seniorhelper.service.AppointmentService;
import edu.fscj.cop3024c.seniorhelper.service.PermissionChecker;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointments;
    private final PermissionChecker permissionChecker;

    public AppointmentController(AppointmentService appointments, PermissionChecker permissionChecker) {
        this.appointments = appointments;
        this.permissionChecker = permissionChecker;
    }

    private void requireView(Integer requesterId, Integer seniorId) {
        if (!permissionChecker.hasViewPermission(requesterId, seniorId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not authorized to view this senior");
        }
    }

    private void requireManage(Integer requesterId, Integer seniorId) {
        if (!permissionChecker.hasManageAppointmentPermission(requesterId, seniorId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not authorized to manage this senior’s appointments");
        }
    }

    /** List appointments for a senior*/
    @GetMapping
    public List<AppointmentDto> list(
            @RequestParam Integer seniorId,
            @RequestParam Integer requesterId
    ) {
        requireView(requesterId, seniorId);
        List<Appointment> list = appointments.findBySeniorId(seniorId);
        return list.stream().map(AppointmentMapper::toDto).collect(Collectors.toList());
    }

    /** Create an appointment for a senior*/
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppointmentDto create(
            @RequestParam Integer seniorId,
            @RequestParam Integer requesterId,
            @Valid @RequestBody AppointmentDto body
    ) {
        requireManage(requesterId, seniorId);
        Appointment entity = AppointmentMapper.toEntity(body);   // senior set in service
        Appointment saved = appointments.create(seniorId, entity);
        return AppointmentMapper.toDto(saved);
    }

    /** Update an appointment */
    @PutMapping("/{appointmentId}")
    public AppointmentDto update(
            @PathVariable Integer appointmentId,
            @RequestParam Integer seniorId,
            @RequestParam Integer requesterId,
            @Valid @RequestBody AppointmentDto body
    ) {
        requireManage(requesterId, seniorId);
        // Service enforces ownership; we just pass the entity fields along
        Appointment updatedFields = AppointmentMapper.toEntity(body);
        Appointment saved = appointments.update(appointmentId, seniorId, updatedFields);
        return AppointmentMapper.toDto(saved);
    }

    /** Delete an appointment */
    @DeleteMapping("/{appointmentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Integer appointmentId,
            @RequestParam Integer seniorId,
            @RequestParam Integer requesterId
    ) {
        requireManage(requesterId, seniorId);
        appointments.delete(appointmentId, seniorId);
    }
}
