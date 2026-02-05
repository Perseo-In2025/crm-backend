package com.sistema.crm_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TipoLeadDto {
    // aqui van los atributos
    private Long idTipoLead;
    private String nombre;
    private boolean estado;

    /*
    * Nota: Puedo usar el Decorador Builder en caso quiera establecer un valor por defecto.
    * @Builder
    * class...{
    *
    * @Builder.Default
    * private Boolean estado = true;
    * }
    * */
}
