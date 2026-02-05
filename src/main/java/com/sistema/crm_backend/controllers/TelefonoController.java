package com.sistema.crm_backend.controllers;

import com.sistema.crm_backend.dto.TelefonoDto;

import com.sistema.crm_backend.servicesInterfaces.ITelefonoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RequestMapping("/telefono")
@RequiredArgsConstructor // constructor
@RestController
public class TelefonoController {

    private final ITelefonoService telefonoService;

    @GetMapping
    public ResponseEntity<List<TelefonoDto>> listar(){
        return ResponseEntity.ok(telefonoService.list());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TelefonoDto> obtenerTelefonoPorId(@PathVariable UUID id){
        return ResponseEntity.ok(telefonoService.listId(id));
    }

    @PostMapping
    public ResponseEntity<Void> eliminar(@PathVariable UUID id){
        telefonoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}