package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import edu.fscj.cop3024c.seniorhelper.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;
    private static final ZoneId Z = ZoneId.of("America/New_York");

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    /** List appointments in a given date range (inclusive) */
    @GetMapping
    public List<Appointment> listRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return service.listBetween(start, end);
    }

    /** List appointments for the week (Mon-Sun) of the given date (or current week if none provided) */
    @GetMapping("/week")
    public List<Appointment> listWeek(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate anchor) {
        return service.listWeek(anchor);
    }

    /** Create a new appointment (requires seniorId to set the owner) */
    @PostMapping
    public Appointment create(@Valid @RequestBody Appointment a,
                              @RequestParam Integer seniorId) {
        return service.createAppointment(a, seniorId);
    }

    /** Get one appointment by ID */
    @GetMapping("/{id}")
    public Appointment getOne(@PathVariable Integer id) {
        return service.findById(id);
    }

    /** Update an appointment (owner stays the same) */
    @PutMapping("/{id}")
    public Appointment update(@PathVariable Integer id,
                              @Valid @RequestBody Appointment a) {
        return service.updateAppointment(id, a);
    }

    /** Delete an appointment */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteAppointment(id);
    }

    /** List all appointments for a given senior */
    @GetMapping("/by-senior/{seniorId}")
    public List<Appointment> bySenior(@PathVariable Integer seniorId) {
        return service.findBySenior(seniorId);
    }
}
