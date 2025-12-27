package com.examly.springapp.controller;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService grievanceCategoryService;

    @PostMapping
    public ResponseEntity<GrievanceCategory> addCategory(@RequestBody GrievanceCategory category) {
        GrievanceCategory saved = grievanceCategoryService.addGrievanceCategory(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllCategories() {
        List<GrievanceCategory> categories = grievanceCategoryService.getAllGrievanceCategories();
        if (categories.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getCategoryById(@PathVariable Long id) {
        GrievanceCategory category = grievanceCategoryService.getGrievanceCategoryById(id);
        if (category == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        return ResponseEntity.ok(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateCategory(@PathVariable Long id, @RequestBody GrievanceCategory category) {
        GrievanceCategory updated = grievanceCategoryService.updateGrievanceCategory(id, category);
        if (updated == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> searchCategories(@PathVariable String keyword) {
        List<GrievanceCategory> results = grievanceCategoryService.searchGrievanceCategories(keyword);
        if (results.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(results);
    }
}
