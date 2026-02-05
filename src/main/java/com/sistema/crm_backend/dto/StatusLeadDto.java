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
public class StatusLeadDto {

    private UUID uuiStatusLead;
    private UUID leadUuid;
    private String canal;
    private String pauta;
    private boolean statusNuevo;
    private LocalDateTime createdAtNuevo;
    private boolean statusAgendado;
    private LocalDateTime createdAgendado;
    private boolean statusPerdido;
    private LocalDateTime createdAtPerdido;
    private boolean statusBloqPendiente;
    private LocalDateTime createdAtBloqPendiente;
    private boolean statusBloqueo;
    private LocalDateTime createdAtBloq;
    private String observacionBloq;
    private boolean approvedBloq;

}
