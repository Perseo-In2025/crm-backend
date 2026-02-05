package com.sistema.crm_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PlantillaDto {

    private Long idPlantilla;
    private UUID usuUuid;
    private String nombre;
    private String contenido;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean estado;

}
