package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.model.Appointment;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class AppointmentService {
   //   Stores appts in memory
    private final Map<Long, Appointment> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(2000);    //  generates appt IDs
    private static final ZoneId Z = ZoneId.of("America/New_York");

    //  Creates some samples
    public AppointmentService() {
        LocalDate today = LocalDate.now(Z);
        create(new Appointment(null, "Doctor appt", "Bring insurance card",
                today.atTime(9,30), today.atTime(10,15), "Mayo"));
        create(new Appointment(null, "Pharmacy pickup", "Meds refill",
                today.plusDays(1).atTime(16,0), today.plusDays(1).atTime(16,15), "CVS"));
        create(new Appointment(null, "Grandkids call", "FaceTime",
                today.plusDays(3).atTime(19,0), today.plusDays(3).atTime(19,30), "Home"));
    }

    //  Adds appt and assigns an ID
    public Appointment create(Appointment a) {
        long id = seq.incrementAndGet();
        a.setId(id);
        store.put(id, a);
        return a;
    }

    //  Returns all appts between 2 dates
    public List<Appointment> listBetween(LocalDate start, LocalDate end) {
        LocalDateTime s = start.atStartOfDay();
        LocalDateTime e = end.plusDays(1).atStartOfDay().minusNanos(1);
        return store.values().stream()
                .filter(a -> !a.getStart().isAfter(e) && !a.getEnd().isBefore(s))
                .sorted(Comparator.comparing(Appointment::getStart))
                .collect(Collectors.toList());
    }

    //  calculates the Mon-Sun week window for a date
    public LocalDate[] weekWindow(LocalDate anchor) {
        DayOfWeek dow = anchor.getDayOfWeek();
        int shift = (dow.getValue() + 6) % 7; // Mon=1..Sun=7 -> 0..6
        LocalDate start = anchor.minusDays(shift);
        LocalDate end = start.plusDays(6);
        return new LocalDate[]{start, end};
    }
}
