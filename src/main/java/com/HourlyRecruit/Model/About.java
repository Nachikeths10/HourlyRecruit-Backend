package com.HourlyRecruit.Model;

import jakarta.persistence.*;

@Entity
public class About {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 5000)
    private String companyDescription;

    public String getCompanyDescription() {
        return companyDescription;
    }

    public void setCompanyDescription(
            String companyDescription) {

        this.companyDescription =
                companyDescription;
    }
}