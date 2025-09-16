package edu.fscj.cop3024c.seniorhelper.Repositories;

import edu.fscj.cop3024c.seniorhelper.Entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

    @Query("SELECT a FROM Appointment a WHERE a.start <= :end AND a.end >= :start")
    List<Appointment> findAppointmentsOverlapping(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}