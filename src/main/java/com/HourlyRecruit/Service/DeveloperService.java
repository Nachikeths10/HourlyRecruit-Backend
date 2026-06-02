package com.HourlyRecruit.Service;

import com.HourlyRecruit.Model.Developer;
import com.HourlyRecruit.Repository.DeveloperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeveloperService {

    @Autowired
    private DeveloperRepository developerRepository;

    public Developer addDeveloper(Developer developer) {
        return developerRepository.save(developer);
    }

    public List<Developer> getAllDevelopers() {
        return developerRepository.findAll();
    }

    public void deleteDeveloper(Long id) {
        developerRepository.deleteById(id);
    }
}