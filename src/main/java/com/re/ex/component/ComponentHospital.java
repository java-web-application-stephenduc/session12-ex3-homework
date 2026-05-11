package com.re.ex.component;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;

@Component
public class ComponentHospital {
    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hospitalHotline;

    @PostConstruct
    public void init() {
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Hospital Hotline: " + hospitalHotline);
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public String getHospitalHotline() {
        return hospitalHotline;
    }
}
