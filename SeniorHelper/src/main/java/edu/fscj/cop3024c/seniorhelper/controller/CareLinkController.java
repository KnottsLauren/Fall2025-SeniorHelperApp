package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.CareLink;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.repository.CareLinkRepository;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/care-links")
public class CareLinkController {

    private final CareLinkRepository links;
    private final UserRepository users;

    public CareLinkController(CareLinkRepository links, UserRepository users) {
        this.links = links;
        this.users = users;
    }

    /** Create a new caretaker to senior link */
    @PostMapping
    public CareLink add(@RequestParam Integer caretakerId,
                        @RequestParam Integer seniorId) {
        User caretaker = users.findById(caretakerId)
                .orElseThrow(() -> new EntityNotFoundException("Caretaker not found"));
        User senior = users.findById(seniorId)
                .orElseThrow(() -> new EntityNotFoundException("Senior not found"));

        // stops duplicate links
        if (links.existsByCaretakerIdAndSeniorId(
                caretaker.getId().longValue(), senior.getId().longValue())) {
            return links.findAll().stream()
                    .filter(c -> c.getCaretaker().getId().equals(caretakerId)
                            && c.getSenior().getId().equals(seniorId))
                    .findFirst().orElseThrow();
        }

        CareLink link = new CareLink();
        link.setCaretaker(caretaker);
        link.setSenior(senior);
        return links.save(link);
    }

    /** List all seniors for a given caretaker */
    @GetMapping("/by-caretaker/{caretakerId}")
    public List<CareLink> byCaretaker(@PathVariable Integer caretakerId) {
        return links.findByCaretakerId(caretakerId);
    }

    /** List all caretakers for a given senior */
    @GetMapping("/by-senior/{seniorId}")
    public List<CareLink> bySenior(@PathVariable Integer seniorId) {
        return links.findBySeniorId(seniorId);
    }

    /** Remove a caretaker to senior link */
    @DeleteMapping
    public void remove(@RequestParam Integer caretakerId,
                       @RequestParam Integer seniorId) {
        links.findAll().stream()
                .filter(c -> c.getCaretaker().getId().equals(caretakerId)
                        && c.getSenior().getId().equals(seniorId))
                .findFirst()
                .ifPresent(links::delete);
    }
}
