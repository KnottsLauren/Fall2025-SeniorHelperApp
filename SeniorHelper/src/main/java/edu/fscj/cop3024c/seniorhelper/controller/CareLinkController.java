package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.CareLink;
import edu.fscj.cop3024c.seniorhelper.model.CareLinkDto;
import edu.fscj.cop3024c.seniorhelper.model.CareLinkMapper;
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

    /** Create a caregiver–senior link */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CareLinkDto create(@RequestParam Integer caregiverId,
                              @RequestParam Integer seniorId) {
        CareLink saved = service.link(caregiverId, seniorId);
        return CareLinkMapper.toDto(saved);
    }

    /** List seniors assigned to a caregiver */
    @GetMapping("/by-caregiver/{caregiverId}")
    public List<CareLinkDto> byCaregiver(@PathVariable Integer caregiverId) {
        return service.forCaregiver(caregiverId).stream()
                .map(CareLinkMapper::toDto)
                .toList();
    }

    /** List caregivers assigned to a senior */
    @GetMapping("/by-senior/{seniorId}")
    public List<CareLinkDto> bySenior(@PathVariable Integer seniorId) {
        return service.forSenior(seniorId).stream()
                .map(CareLinkMapper::toDto)
                .toList();
    }

    /** Remove a caregiver–senior link */
    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@RequestParam Integer caregiverId, @RequestParam Integer seniorId) {
        service.remove(caregiverId, seniorId);
    }
}
