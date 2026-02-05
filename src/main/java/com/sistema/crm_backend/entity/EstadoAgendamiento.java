package com.sistema.crm_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name= "estado_agendamiento")
public class EstadoAgendamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_agendamiento")
    private Long idAgendamiento;

    @Column(name = "nombre", length = 50, nullable = false)
    private String nombre;

    @Column(name = "estado")
    private Boolean estado;

}
