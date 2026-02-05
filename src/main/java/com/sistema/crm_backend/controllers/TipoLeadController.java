package com.sistema.crm_backend.controllers;


import org.springframework.web.bind.annotation.*;


@RequestMapping("/tipo-lead")
@RestController
public class TipoLeadController {


    @GetMapping()
    public String getTipoLead(){
        return "Retornando todos los list";
    }

    @GetMapping("/{id}")
    public String getLeadById(@PathVariable Long id){
        return  "retornando un lead por ID: " + id;
    }

    @PostMapping()
    public String postTipoLead(){
        return "Creando un nuevo tipo de lead";
    }

}
