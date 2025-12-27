package com.examly.springapp.controller;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    @Autowired
    private GrievanceService grievanceService;

    @PostMapping
    public ResponseEntity<?> addGrievance(@RequestBody Grievance grievance) {
        if (grievance.getTitle() == null || grievance.getTitle().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Grievance savedGrievance = grievanceService.addGrievance(grievance);
        return new ResponseEntity<>(savedGrievance, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllGrievances() {
        List<Grievance> grievances = grievanceService.getAllGrievances();

        if (grievances.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(grievances);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getGrievanceById(@PathVariable Long id) {

        Grievance grievance = grievanceService.getGrievanceById(id);

        if (grievance == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Grievance not found");
        }

        return ResponseEntity.ok(grievance);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateGrievance(
            @PathVariable Long id,
            @RequestBody Grievance grievance) {

        Grievance updatedGrievance = grievanceService.updateGrievance(id, grievance);

        if (updatedGrievance == null) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Grievance not found");
        }

        return ResponseEntity.ok(updatedGrievance);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGrievance(@PathVariable Long id) {

        grievanceService.deleteGrievance(id);
        return ResponseEntity.noContent().build();
    }
}
