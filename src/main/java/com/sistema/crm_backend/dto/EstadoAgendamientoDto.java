package com.sistema.crm_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstadoAgendamientoDto {

    private Long idAgendamiento;
    private String nombre;
    private boolean estado;

}
