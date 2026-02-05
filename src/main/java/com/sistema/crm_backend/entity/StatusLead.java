package com.sistema.crm_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "status_lead")
public class StatusLead {

    @Id
    @UuidGenerator
    @Column(name = "uuid_status_lead", nullable = false)
    private UUID uuidStatusLead; 
    
    @Column(name = "lead_uuid", nullable = false)
    private UUID leadUuid;

    @Column(name = "canal", length = 100, nullable = false)
    private String canal;

    @Column(name = "pauta", length = 100, nullable = false)
    private String pauta;

    @Column(name = "status_nuevo")
    private Boolean statusNuevo;

    @Column(name = "created_at_nuevo")
    private LocalDateTime createdAtNuevo; 

    @Column(name = "status_en_trabajo")
    private Boolean statusEnTrabajo;

    @Column(name = "created_at_en_trabajo")
    private LocalDateTime createdAtEnTrabajo;

    @Column(name = "status_agendado")
    private Boolean statusAgendado;
    
    @Column(name = "created_at_agendado") 
    private LocalDateTime createdAtAgendado;

    @Column(name = "status_perdido")
    private Boolean statusPerdido;

    @Column(name = "created_at_perdido")
    private LocalDateTime createdAtPerdido;

    @Column(name = "status_bloq_pendiente")
    private Boolean statusBloqPendiente;

    @Column(name = "created_at_bloq_pend")
    private LocalDateTime createdAtBloqPend;

    @Column(name = "status_bloqueo") 
    private Boolean statusBloqueo;
    
    @Column(name = "created_at_bloq")
    private LocalDateTime createdAtBloq;

    @Column(name = "observacion_bloq")
    private String observacionBloq;

    @Column(name = "approved_bloq") 
    private Boolean approvedBloq;
  
}