package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.model.Senior;
import edu.fscj.cop3024c.seniorhelper.service.SeniorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/seniors")
public class SeniorController {

    private final SeniorService service;

    public SeniorController(SeniorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Senior> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public Senior get(@PathVariable Long id) {
        return service.get(id);
    }

    // POST /api/seniors  (return 201 Created)
    @PostMapping
    public ResponseEntity<Senior> create(@Valid @RequestBody Senior s) {
        Senior saved = service.create(s);
        return ResponseEntity.created(URI.create("/api/seniors/" + saved.getId())).body(saved);
    }

    // PUT /api/seniors/{id}
    @PutMapping("/{id}")
    public Senior update(@PathVariable Long id, @Valid @RequestBody Senior s) {
        return service.update(id, s);
    }

    // DELETE /api/seniors/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
