package com.HourlyRecruit.Service;

import com.HourlyRecruit.Model.About;
import com.HourlyRecruit.Repository.AboutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AboutService {

    @Autowired
    private AboutRepository aboutRepository;

    public About saveAbout(About about) {
        return aboutRepository.save(about);
    }

    public About getAbout(Long id) {
        return aboutRepository.findById(id).orElse(null);
    }
}