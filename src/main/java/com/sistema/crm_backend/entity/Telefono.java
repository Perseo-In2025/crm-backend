package com.sistema.crm_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;


import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "telefono")
public class Telefono {

    @Id
    @UuidGenerator
    @Column(name="uuid_telefono", nullable = false)
    private UUID uuidTelefono;

    @Column(name="usu_uuid", nullable = false)
    private UUID usuUuid;

    @Column(name="numero_telefono", length = 30, nullable = false)
    private String numeroTelefono;

    @Column(name= "estado")
    private Boolean estado;

}