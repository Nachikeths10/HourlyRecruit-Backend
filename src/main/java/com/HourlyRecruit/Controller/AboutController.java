package com.HourlyRecruit.Controller;

import com.HourlyRecruit.Model.About;
import com.HourlyRecruit.Service.AboutService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/about")
@CrossOrigin("*")
public class AboutController {

    @Autowired
    private AboutService aboutService;

    @PostMapping
    public About saveAbout(@RequestBody About about) {
        return aboutService.saveAbout(about);
    }

    @GetMapping("/{id}")
    public About getAbout(@PathVariable Long id) {
        return aboutService.getAbout(id);
    }
}