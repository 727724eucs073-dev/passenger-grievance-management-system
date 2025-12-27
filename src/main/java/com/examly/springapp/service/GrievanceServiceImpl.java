package com.examly.springapp.service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GrievanceServiceImpl implements GrievanceService {

    @Autowired
    private GrievanceRepository grievanceRepository;

    @Override
    public Grievance addGrievance(Grievance grievance) {
        return grievanceRepository.save(grievance);
    }

    @Override
    public List<Grievance> getAllGrievances() {
        return grievanceRepository.findAll();
    }

    @Override
    public Grievance getGrievanceById(Long id) {
        Optional<Grievance> optional = grievanceRepository.findById(id);
        return optional.orElse(null);
    }

    @Override
    public Grievance updateGrievance(Long id, Grievance grievance) {
        return grievanceRepository.findById(id).map(existing -> {
            existing.setTitle(grievance.getTitle());
            existing.setDescription(grievance.getDescription());
            existing.setPriority(grievance.getPriority());
            existing.setComplainant(grievance.getComplainant());
            existing.setGrievanceCategory(grievance.getGrievanceCategory());
            return grievanceRepository.save(existing);
        }).orElse(null);
    }

    @Override
    public void deleteGrievance(Long id) {
        grievanceRepository.deleteById(id);
    }
}
