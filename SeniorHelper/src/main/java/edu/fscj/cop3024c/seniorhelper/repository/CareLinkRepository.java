package edu.fscj.cop3024c.seniorhelper.repository;

import edu.fscj.cop3024c.seniorhelper.entities.CareLink;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CareLinkRepository extends JpaRepository<CareLink, Long> {
    boolean existsByCaretakerIdAndSeniorId(Long caretakerId, Long seniorId);
}
