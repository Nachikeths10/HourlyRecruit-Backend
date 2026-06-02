package com.HourlyRecruit.Dto;

import com.HourlyRecruit.Enums.DeveloperRole;

public class DeveloperDTO {

    private Long id;

    private String developerName;

    private DeveloperRole role;

    private String smallDescription;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDeveloperName() {
        return developerName;
    }

    public void setDeveloperName(String developerName) {
        this.developerName = developerName;
    }

    public DeveloperRole getRole() {
        return role;
    }

    public void setRole(DeveloperRole role) {
        this.role = role;
    }

    public String getSmallDescription() {
        return smallDescription;
    }

    public void setSmallDescription(String smallDescription) {
        this.smallDescription = smallDescription;
    }
}