package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.Appointment;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {

    /** Find appointments whose time window overlaps the given range */
    @Query("SELECT a FROM Appointment a WHERE a.start <= :end AND a.end >= :start")
    List<Appointment> findAppointmentsOverlapping(@Param("start") LocalDateTime start,
                                                  @Param("end") LocalDateTime end);

    /** Eager-load senior relationship when fetching by ID */
    @EntityGraph(attributePaths = "senior")
    Optional<Appointment> findById(Integer id);

    /** Find all appointments owned by a given senior */
    List<Appointment> findBySeniorId(Integer seniorId);
}
