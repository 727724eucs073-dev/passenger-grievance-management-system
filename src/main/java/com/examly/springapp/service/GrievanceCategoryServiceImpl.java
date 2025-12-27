package com.examly.springapp.service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository categoryRepository;

    @Override
    public GrievanceCategory addGrievanceCategory(GrievanceCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllGrievanceCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public GrievanceCategory getGrievanceCategoryById(Long id) {
        Optional<GrievanceCategory> optional = categoryRepository.findById(id);
        return optional.orElse(null);
    }

    @Override
    public GrievanceCategory updateGrievanceCategory(Long id, GrievanceCategory category) {
        return categoryRepository.findById(id).map(existing -> {
            existing.setCategoryName(category.getCategoryName());
            existing.setDescription(category.getDescription());
            existing.setDepartment(category.getDepartment());
            return categoryRepository.save(existing);
        }).orElse(null);
    }

    @Override
    public void deleteGrievanceCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    @Override
    public List<GrievanceCategory> searchGrievanceCategories(String keyword) {
        return categoryRepository.findByCategoryNameContainingIgnoreCase(keyword);
    }
}
