package com.st.bai1.session07.bai1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
class HomeController {

    @GetMapping({"/about"})
    public String getAbout(){
        return "home/about";
    }
    @GetMapping({"/contact"})
    public String getContact(){
        return "home/contact";
    }
    @GetMapping({"/", "/home"})
    public String getHome(){
        return "home/index";
    }

}
