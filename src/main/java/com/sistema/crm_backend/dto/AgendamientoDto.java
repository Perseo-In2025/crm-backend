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
public class AgendamientoDto {

    private UUID uuidAgendamiento;
    private UUID leadUuid;
    private Long sedeId;
    private Long especialidadId;
    private UUID proceUuid;
    private UUID paqueteUuid;
    private UUID pacienteUuid;
    private UUID trabajadorUuid;
    private Long estadoAgenId;
    private LocalDateTime createdAt;
    private LocalDateTime horaInicio;
    private LocalDateTime horaFin;
    private String observaciones;
    private String tipoPaciente;
    private String canal;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt;

}
