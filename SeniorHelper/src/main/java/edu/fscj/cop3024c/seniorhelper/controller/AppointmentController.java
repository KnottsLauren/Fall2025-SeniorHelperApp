package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import edu.fscj.cop3024c.seniorhelper.service.AppointmentService;
import edu.fscj.cop3024c.seniorhelper.service.PermissionChecker;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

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

    /** List appointments for a senior */
    @GetMapping
    public List<Appointment> list(
            @RequestParam Integer seniorId,
            @RequestParam Integer requesterId
    ) {
        requireView(requesterId, seniorId);
        return appointments.findBySeniorId(seniorId);
    }

    /** Create an appointment for a senior */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Appointment create(
            @RequestParam Integer seniorId,
            @RequestParam Integer requesterId,
            @RequestBody Appointment body
    ) {
        requireManage(requesterId, seniorId);
        return appointments.create(seniorId, body);
    }

    /** Update an appointment */
    @PutMapping("/{appointmentId}")
    public Appointment update(
            @PathVariable Integer appointmentId,
            @RequestParam Integer seniorId,
            @RequestParam Integer requesterId,
            @RequestBody Appointment body
    ) {
        requireManage(requesterId, seniorId);
        return appointments.update(appointmentId, seniorId, body);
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
