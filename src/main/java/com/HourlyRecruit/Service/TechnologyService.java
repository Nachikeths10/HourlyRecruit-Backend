package com.HourlyRecruit.Service;

import com.HourlyRecruit.Model.Technology;
import com.HourlyRecruit.Repository.TechnologyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TechnologyService {

    @Autowired
    private TechnologyRepository technologyRepository;

    public Technology addTechnology(Technology technology) {
        return technologyRepository.save(technology);
    }

    public List<Technology> getAllTechnologies() {
        return technologyRepository.findAll();
    }

    public void deleteTechnology(Long id) {
        technologyRepository.deleteById(id);
    }
}