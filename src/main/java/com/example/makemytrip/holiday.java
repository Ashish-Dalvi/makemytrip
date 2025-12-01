package com.example.makemytrip;

import org.springframework.web.bind.annotation.GetMapping;

public class holiday {
    @GetMapping("/holiday")
    public String getData() {return "Please book holiday from indigo ;"; }
}
