package com.HourlyRecruit.Controller;

import com.HourlyRecruit.Model.Technology;
import com.HourlyRecruit.Service.TechnologyService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/technology")
@CrossOrigin("*")
public class TechnologyController {

    @Autowired
    private TechnologyService technologyService;

    @PostMapping
    public Technology addTechnology(@RequestBody Technology technology) {
        return technologyService.addTechnology(technology);
    }

    @GetMapping
    public List<Technology> getAllTechnologies() {
        return technologyService.getAllTechnologies();
    }

    @DeleteMapping("/{id}")
    public String deleteTechnology(@PathVariable Long id) {
        technologyService.deleteTechnology(id);
        return "Technology Deleted Successfully";
    }
}