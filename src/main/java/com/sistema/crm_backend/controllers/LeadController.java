package com.sistema.crm_backend.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/lead")
@RestController
public class LeadController {

    @GetMapping()
    public String getLead(){
        return "";
    }

}
