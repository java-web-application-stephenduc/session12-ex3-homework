package com.re.ex.controller;

import com.re.ex.component.ComponentHospital;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomeController {
    private final ComponentHospital componentHospital;

    public HomeController(ComponentHospital componentHospital) {
        this.componentHospital = componentHospital;
    }

    @GetMapping
    public String home(Model model) {
        model.addAttribute("hospitalName", componentHospital.getHospitalName());
        model.addAttribute("hospitalHotline", componentHospital.getHospitalHotline());
        return "home";
    }
}
