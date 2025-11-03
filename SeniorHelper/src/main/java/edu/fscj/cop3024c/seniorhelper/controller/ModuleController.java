package edu.fscj.cop3024c.seniorhelper.controller;

import edu.fscj.cop3024c.seniorhelper.entities.Module;
import edu.fscj.cop3024c.seniorhelper.model.ModuleDto;
import edu.fscj.cop3024c.seniorhelper.service.ModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/modules")
public class ModuleController {

    @Autowired
    private ModuleService moduleService;
    public ModuleController(ModuleService moduleService) { this.moduleService = moduleService; }

    private static final Logger logger = LoggerFactory.getLogger(ModuleController.class);

    /* ----- Module Endpoints ----- */
    // 1. Retrieve all existing modules
    @GetMapping
    public List<ModuleDto> getAllModules() {
        logger.info("Fetching all modules...");
        List<ModuleDto> modules = moduleService.findAll();
        logger.debug("Successfully fetched {} modules", modules.size());
        return modules;
        // return moduleService.findAll();
    }
    // 2. Retrieve an existing module
    @GetMapping("/{id}")
    public ResponseEntity<ModuleDto> getModuleById(@PathVariable Long id) {
        logger.info("Fetching module with ID: {}", id);
        ModuleDto module = moduleService.findById(id);
        logger.debug("Found module details: {}", module);
        return ResponseEntity.ok(module);
    }
    // 3. Create a new module
    @PostMapping
    public ResponseEntity<ModuleDto> create(@RequestBody ModuleDto moduleDto) {
        logger.info("Creating new module with title: {}", moduleDto.getTitle());
        ModuleDto module = moduleService.createModule(moduleDto);
        logger.info("Successfully created module with ID: {}", module.getId());
        return ResponseEntity.ok(module);
    }
    // 4. Update module by its ID
    @PutMapping("/{moduleId}")
    public ResponseEntity<ModuleDto> update(@PathVariable Long moduleId, @RequestBody ModuleDto moduleDto) {
        logger.info("Updating module with ID: {}", moduleId);
        ModuleDto module = moduleService.updateModule(moduleId, moduleDto);
        logger.info("Successfully updated module with ID: {}", module.getId());
        return ResponseEntity.ok(module);
    }
    // 5. Delete module by its ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Module> deleteModule(@PathVariable Long id) {
        logger.debug("Attempting to delete module with ID: {}", id);
        moduleService.delete(id);
        logger.info("Successfully deleted module with ID: {}", id);
        return ResponseEntity.noContent().build();
    }
}