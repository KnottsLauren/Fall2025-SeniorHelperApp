package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;

// AppointmentRepository.java
@org.springframework.stereotype.Repository
public interface AppointmentRepository extends org.springframework.data.jpa.repository.JpaRepository<Appointment, Integer> {

    // Overlap if starts before the window ends AND ends after the window starts
    @org.springframework.data.jpa.repository.Query("""
        select a from Appointment a
        where a.start <= :end and a.end >= :start
    """)
    java.util.List<Appointment> findAppointmentsOverlapping(
            java.time.LocalDateTime start, java.time.LocalDateTime end
    );

    java.util.List<Appointment> findBySeniorId(Integer seniorId);
}
