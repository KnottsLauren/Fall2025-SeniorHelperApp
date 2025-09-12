package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.service.ModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modules")
public class ModuleController {

    @Autowired
    private final ModuleService moduleService;

    public ModuleController(ModuleService moduleService) {
        this.moduleService = moduleService;
    }

    // Module Endpoints
    // 1. Retrieve all existing modules
    @GetMapping
    public List<Module> getAllModules() {
        return moduleService.findAll();
    }
    // 2. Retrieve an existing module
    @GetMapping("/{id}")
    public ResponseEntity<Module> getModuleById(@PathVariable Long id) {
        Module foundModule = moduleService.findById(id);
        if (foundModule != null) {
            return ResponseEntity.status(200).body(foundModule);
        } else {
            return ResponseEntity.notFound().build();   // 404
        }
    }
    // 3. Create a new module
    @PostMapping
    public ResponseEntity<Module> createModule(@RequestBody Module module) {
        Module newModule = moduleService.save(module);
        return ResponseEntity.status(201).body(newModule);
    }
    // 4. Update existing module by its ID
    @PutMapping("/{id}")
    public ResponseEntity<Module> updateModule(@PathVariable Long id, @RequestBody Module module) {
        Module existingModule = moduleService.findById(id);
        if (existingModule != null) {
            existingModule.setTitle(module.getTitle());
            existingModule.setDescription(module.getDescription());
            existingModule.setLessons(module.getLessons());
            Module updatedPlan = moduleService.save(existingModule);
            return ResponseEntity.status(200).body(updatedPlan);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    // 5. Delete existing module by its ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Module> deleteModule(@PathVariable Long id) {
        moduleService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}