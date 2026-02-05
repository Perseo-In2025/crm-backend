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

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="agendamiento")
public class Agendamiento {
    
    @Id
    @UuidGenerator
    @Column(name = "uuid_agendamiento", columnDefinition = "uuid")
    private UUID uuidAgendamiento;

    @Column(name = "lead_uuid",columnDefinition = "uuid")
    private UUID leadUuid;

    @Column(name = "sede_id")
    private Long sedeId;

    @Column(name = "especialidad_id")
    private Long especialidadId;

    @Column(name = "proce_uuid")
    private UUID proceUuid;

    @Column(name = "paquete_uuid")
    private UUID paqueteUuid;

    @Column(name = "paciente_uuid")
    private UUID pacienteUui;

    @Column(name = "trabajador_uuid")
    private UUID trabajadorUuid;

    @Column(name = "estado_agen_id")
    private Long estadoAgenId;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "hora_inicio")
    private LocalDateTime horaInicio;
    
    @Column(name = "hora_fin")
    private LocalDateTime horaFin;
    
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;

    @Column(name = "tipo_paciente", length = 250)
    private String tipoPaciente;
    
    @Column(name = "canal", length = 250)
    private String canal;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;
}
