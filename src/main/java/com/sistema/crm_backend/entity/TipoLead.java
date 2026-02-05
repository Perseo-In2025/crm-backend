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
@Table(name="tipo_lead")
public class TipoLead {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_tipo_lead", nullable = false)
    private Long idTipoLead;

    @Column(name="nombre", length = 100,  nullable = false)
    private String nombre;

    @Column(name= "estado", nullable = false)
    private Boolean estado;

}