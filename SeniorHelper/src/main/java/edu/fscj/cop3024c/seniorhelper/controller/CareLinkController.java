package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.CareLink;
import edu.fscj.cop3024c.seniorhelper.service.CareLinkService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/care-links")
public class CareLinkController {

    private final CareLinkService service;

    public CareLinkController(CareLinkService service) {
        this.service = service;
    }

    /** Create a new caregiver - senior link */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CareLink add(@RequestParam Integer caregiverId, @RequestParam Integer seniorId) {
        return service.add(caregiverId, seniorId);
    }

    /** List seniors assigned to a caregiver */
    @GetMapping("/by-caregiver/{caregiverId}")
    public List<CareLink> byCaregiver(@PathVariable Integer caregiverId) {
        return service.forCaregiver(caregiverId);
    }

    /** List caregivers assigned to a senior */
    @GetMapping("/by-senior/{seniorId}")
    public List<CareLink> bySenior(@PathVariable Integer seniorId) {
        return service.forSenior(seniorId);
    }

    /** Remove a caregiver–senior link */
    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@RequestParam Integer caregiverId, @RequestParam Integer seniorId) {
        service.remove(caregiverId, seniorId);
    }
}
