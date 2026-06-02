



package com.HourlyRecruit.Controller;

import com.HourlyRecruit.Model.HowItWorks;
import com.HourlyRecruit.Service.HowItWorksService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/howitworks")
@CrossOrigin("*")
public class HowItWorksController {

    @Autowired
    private HowItWorksService howItWorksService;

    @PostMapping
    public HowItWorks save(@RequestBody HowItWorks howItWorks) {
        return howItWorksService.save(howItWorks);
    }

    @GetMapping("/{id}")
    public HowItWorks get(@PathVariable Long id) {
        return howItWorksService.get(id);
    }
}
