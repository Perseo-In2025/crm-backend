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
public class LeadDto {

    private UUID uuidLead;
    private UUID telefonoUuid;
    private UUID trabajadorUuid;
    private Long tipoLeadId;
    private String numeroTelefono;
    private String nombUsu;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean isBotActive;
    private boolean estado;

}
