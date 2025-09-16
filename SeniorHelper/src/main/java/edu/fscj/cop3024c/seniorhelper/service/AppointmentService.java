package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.Entities.Appointment;
import edu.fscj.cop3024c.seniorhelper.Repositories.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;
      //   Stores appts in memory
      //private final Map<Integer, Appointment> store = new ConcurrentHashMap<>();
      //private final AtomicInteger seq = new AtomicInteger(2000);    //  generates appt IDs
        private static final ZoneId Z = ZoneId.of("America/New_York");

    public AppointmentService() { }
   /*  Adds appt and assigns an ID
    public Appointment create(Appointment a) {
        Integer id = (int) seq.incrementAndGet();
        a.setId(id);
        store.put(id, a);
        return a;
    }
*/

    /*  Returns all appts between 2 dates
    public List<Appointment> listBetween(LocalDate start, LocalDate end) {
        LocalDateTime s = start.atStartOfDay();
        LocalDateTime e = end.plusDays(1).atStartOfDay().minusNanos(1);
        return store.values().stream()
                .filter(a -> !a.getStart().isAfter(e) && !a.getEnd().isBefore(s))
                .sorted(Comparator.comparing(Appointment::getStart))
                .collect(Collectors.toList());
    }
*/

        // Create a new appointment
        public Appointment createAppointment(Appointment appointment) {
            return appointmentRepository.save(appointment);
        }

        // List appointments overlapping a date range
        public List<Appointment> listBetween(LocalDate start, LocalDate end) {
            LocalDateTime startOfDay = start.atStartOfDay();
            LocalDateTime endOfDay = end.atTime(23, 59, 59);

            // Overlapping appointments: start <= endOfDay AND end >= startOfDay
            return appointmentRepository.findAppointmentsOverlapping(startOfDay, endOfDay);
        }

        // List appointments for the week of a given date
        public List<Appointment> listWeek(LocalDate anchor) {
            LocalDate ref = (anchor == null) ? LocalDate.now(Z) : anchor;

            LocalDate startOfWeek = ref.with(java.time.temporal.TemporalAdjusters.previousOrSame(java.time.DayOfWeek.MONDAY));
            LocalDate endOfWeek = ref.with(java.time.temporal.TemporalAdjusters.nextOrSame(java.time.DayOfWeek.SUNDAY));

            return listBetween(startOfWeek, endOfWeek);
        }

        // Optional: generate sample appointments
        public void initSamples() {
            LocalDate today = LocalDate.now(Z);

            if (appointmentRepository.count() == 0) {
                appointmentRepository.save(new Appointment(
                        "Doctor appt", "Bring insurance card",
                        today.atTime(9, 30), today.atTime(10, 15), "Mayo"
                ));
                appointmentRepository.save(new Appointment(
                        "Pharmacy pickup", "Meds refill",
                        today.plusDays(1).atTime(16, 0), today.plusDays(1).atTime(16, 15), "CVS"
                ));
                appointmentRepository.save(new Appointment(
                        "Grandkids call", "FaceTime",
                        today.plusDays(3).atTime(19, 0), today.plusDays(3).atTime(19, 30), "Home"
                ));
            }
        }
    }
    /* calculates the Mon-Sun week window for a date
    public LocalDate[] weekWindow(LocalDate anchor) {
        DayOfWeek dow = anchor.getDayOfWeek();
        int shift = (dow.getValue() + 6) % 7; // Mon=1..Sun=7 -> 0..6
        LocalDate start = anchor.minusDays(shift);
        LocalDate end = start.plusDays(6);
        return new LocalDate[]{start, end};}
*/

