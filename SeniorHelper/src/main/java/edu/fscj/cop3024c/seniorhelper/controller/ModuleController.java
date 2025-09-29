package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.model.ModuleDto;
import edu.fscj.cop3024c.seniorhelper.service.ModuleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/modules")
public class ModuleController {

    @Autowired
    private ModuleService moduleService;
    public ModuleController(ModuleService moduleService) { this.moduleService = moduleService; }

    // Module Endpoints
    // 1. Retrieve all existing modules
    @GetMapping
    public List<ModuleDto> getAllModules() {
        return moduleService.findAll();
    }

    // 2. Retrieve an existing module
    @GetMapping("/{id}")
    public ResponseEntity<ModuleDto> getModuleById(@PathVariable Long id) {
        return ResponseEntity.ok(moduleService.findById(id));
    }

    // 3. Create a new module
    @PostMapping
    public ResponseEntity<ModuleDto> create(@RequestBody ModuleDto moduleDto) {
        ModuleDto module = moduleService.createModule(moduleDto);
        return ResponseEntity.ok(module);
    }
//    @PostMapping
//    public ResponseEntity<ModuleDto> createModule(@Valid @RequestBody ModuleDto moduleDto) {
//        ModuleDto newModule = moduleService.save(moduleDto);
//        return ResponseEntity.status(201).body(newModule);
//    }

    // 4. Update module by its ID
    @PutMapping("/{moduleId}")
    public ResponseEntity<ModuleDto> update(@PathVariable Long moduleId, @RequestBody ModuleDto moduleDto) {
        ModuleDto module = moduleService.updateModule(moduleId, moduleDto);
        return ResponseEntity.ok(module);
    }
//    @PutMapping("/{id}")
//    public ResponseEntity<ModuleDto> updateModule(@PathVariable Long id, @RequestBody ModuleDto moduleDto) {
//        ModuleDto updatedModule = moduleService.update(id, moduleDto);
//        return ResponseEntity.ok(updatedModule);
//    }

    // 5. Delete module by its ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Module> deleteModule(@PathVariable Long id) {
        moduleService.delete(id);
        return ResponseEntity.noContent().build();  //204 standard response
    }
}