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
public class TelefonoDto {

    private UUID uuidTelefono;
    private UUID usuUuid;
    private String numeroTelefono;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private boolean estado;

}
