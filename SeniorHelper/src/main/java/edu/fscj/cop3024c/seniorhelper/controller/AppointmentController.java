package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.Appointment;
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

    //  Connects the controller to the AppointmentService
    public AppointmentController(AppointmentService service) { this.service = service; }

    // gets appointments between 2 dates
    @GetMapping
    public List<Appointment> listRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        return service.listBetween(start, end);
    }

    // get all appointments for the week of the given date. Uses current date if nothing is given
    @GetMapping("/week")
    public List<Appointment> listWeek(@RequestParam(required = false)
                                      @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
                                      LocalDate anchor) {
        LocalDate a = (anchor == null) ? LocalDate.now(Z) : anchor;
        LocalDate[] win = service.weekWindow(a);
        return service.listBetween(win[0], win[1]);
    }

    // create a new appointment
    @PostMapping
    public Appointment create(@Valid @RequestBody Appointment a) {
        return service.create(a);
    }
}

