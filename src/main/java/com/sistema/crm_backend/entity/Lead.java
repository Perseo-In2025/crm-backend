package com.sistema.crm_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "lead")
public class Lead {

    @Id
    @UuidGenerator
    @Column(name = "uuid_lead")
    private UUID uuidLead;

    @Column(name = "telefono_uuid", nullable = false)
    private UUID telefonoUuid;

    @Column(name = "trabajador_uuid")
    private UUID trabajadorUuid;

    @Column(name = "tipo_lead_id", nullable = false)
    private Long tipoLead;

    @Column(name = "numero_telefono", length = 30)
    private String numeroTelefono;

    @Column(name = "nom_usu", length = 250)
    private String nomUsu;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updateddAt;

    @Column(name = "is_bot_active")
    private Boolean isBotActive;

    @Column(name = "estado")
    private Boolean estado;

}
