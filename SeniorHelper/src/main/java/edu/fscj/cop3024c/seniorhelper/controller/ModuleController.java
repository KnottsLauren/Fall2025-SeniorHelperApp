package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.model.ModuleDto;
import edu.fscj.cop3024c.seniorhelper.service.ModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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
    public List<ModuleDto> getAllModules() {
        return moduleService.findAll();
    }
    // 2. Retrieve an existing module
    @GetMapping("/{id}")
    public ResponseEntity<ModuleDto> getModuleById(@PathVariable Long id) {
        ModuleDto moduleDto = moduleService.findById(id);
        return ResponseEntity.ok(moduleDto);
    }
    // 3. Create a new module
    @PostMapping
    public ResponseEntity<ModuleDto> createModule(@RequestBody ModuleDto moduleDto) {
        ModuleDto newModule = moduleService.save(moduleDto);
        return ResponseEntity.status(201).body(newModule);
    }
    // 4. Update existing module by its ID
    @PutMapping("/{id}")
    public ResponseEntity<ModuleDto> updateModule(@PathVariable Long id, @RequestBody ModuleDto moduleDto) {
        ModuleDto updatedModule = moduleService.update(id, moduleDto);
        return ResponseEntity.ok(updatedModule);
    }
    // 5. Delete existing module by its ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Module> deleteModule(@PathVariable Long id) {
        moduleService.deleteById(id);
        return ResponseEntity.noContent().build();  //204 standard response
    }
}