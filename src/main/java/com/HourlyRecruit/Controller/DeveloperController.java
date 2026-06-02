package com.HourlyRecruit.Controller;

import com.HourlyRecruit.Model.Developer;
import com.HourlyRecruit.Service.DeveloperService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/developers")
@CrossOrigin("*")
public class DeveloperController {

    @Autowired
    private DeveloperService developerService;

    @PostMapping
    public Developer addDeveloper(@RequestBody Developer developer) {
        return developerService.addDeveloper(developer);
    }

    @GetMapping
    public List<Developer> getAllDevelopers() {
        return developerService.getAllDevelopers();
    }

    @DeleteMapping("/{id}")
    public String deleteDeveloper(@PathVariable Long id) {
        developerService.deleteDeveloper(id);
        return "Developer Deleted Successfully";
    }
}


