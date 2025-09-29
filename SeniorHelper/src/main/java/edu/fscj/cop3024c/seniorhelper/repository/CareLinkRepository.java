package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.CareLink;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CareLinkRepository extends JpaRepository<CareLink, Long> {

    /** Check if a caretaker–senior link already exists */
    boolean existsByCaretakerIdAndSeniorId(Long caretakerId, Long seniorId);

    /** Find all links for a caretaker */
    List<CareLink> findByCaretakerId(Integer caretakerId);

    /** Find all links for a senior */
    List<CareLink> findBySeniorId(Integer seniorId);
}
