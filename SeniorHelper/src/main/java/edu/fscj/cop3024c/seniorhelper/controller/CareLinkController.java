package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.CareLink;
import edu.fscj.cop3024c.seniorhelper.model.CareLinkDto;
import edu.fscj.cop3024c.seniorhelper.model.CareLinkMapper;
import edu.fscj.cop3024c.seniorhelper.service.CareLinkService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/care-links")
public class CareLinkController {

    private final CareLinkService service;

    public CareLinkController(CareLinkService service) {
        this.service = service;
    }

    private static final Logger logger = LoggerFactory.getLogger(CareLinkController.class);

    /** Create a caregiver-senior link */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CareLinkDto create(@PathVariable Integer caregiverId,
                              @PathVariable Integer seniorId,
                              @RequestBody @Valid CareLinkDto dto) {
        try {
            CareLink saved = service.link(caregiverId, seniorId);
            logger.info("Caregiver linked to senior successfully: {}", saved);
            return CareLinkMapper.toDto(saved);
        } catch (Exception e) {
            logger.error("Error creating Caregiver link: {}", e.getMessage());
            throw e;
        }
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

    /** Update an existing caregiver-senior link */
    @PutMapping
    public CareLinkDto update(@PathVariable Integer caregiverId,
                              @PathVariable Integer seniorId,
                              @RequestBody @Valid CareLinkDto dto) {
        try {
            CareLink updated = service.link(caregiverId, seniorId);
            logger.info("Caregiver was updated for senior: {}", updated);
            return CareLinkMapper.toDto(updated);
        } catch (Exception e) {
            logger.error("Error updating Caregiver link: {}", e.getMessage());
            throw e;
        }
    }

    /** Remove a caregiver–senior link */
    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@RequestParam Integer caregiverId, @RequestParam Integer seniorId) {
        service.remove(caregiverId, seniorId);
    }
}

//    /** Create a caregiver–senior link */
//    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
//    public CareLinkDto create(@RequestParam Integer caregiverId,
//                              @RequestParam Integer seniorId) {

//        CareLink saved = service.link(caregiverId, seniorId);
//        return CareLinkMapper.toDto(saved);
//    }

