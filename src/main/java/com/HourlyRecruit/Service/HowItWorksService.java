package com.HourlyRecruit.Service;

import com.HourlyRecruit.Model.HowItWorks;
import com.HourlyRecruit.Repository.HowItWorksRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HowItWorksService {

    @Autowired
    private HowItWorksRepository howItWorksRepository;

    public HowItWorks save(HowItWorks howItWorks) {
        return howItWorksRepository.save(howItWorks);
    }

    public HowItWorks get(Long id) {
        return howItWorksRepository.findById(id).orElse(null);
    }
}