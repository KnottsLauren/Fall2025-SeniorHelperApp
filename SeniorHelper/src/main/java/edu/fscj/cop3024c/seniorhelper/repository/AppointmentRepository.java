package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.EntityGraph;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

    @Query("SELECT a FROM Appointment a WHERE a.start <= :end AND a.end >= :start")
    List<Appointment> findAppointmentsOverlapping(@Param("start") LocalDateTime start,
                                                  @Param("end") LocalDateTime end);

    @EntityGraph(attributePaths = "senior")
    Optional<Appointment> findById(Integer id);
}
