package com.HourlyRecruit.Repository;

import com.HourlyRecruit.Model.Technology;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TechnologyRepository extends JpaRepository<Technology, Long> {
}