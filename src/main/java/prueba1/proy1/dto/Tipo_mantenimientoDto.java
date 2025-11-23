package prueba1.proy1.dto;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tipo_mantenimientoDto {

    private Long id;
    private String nombre;
    private String descripcion;
    private Integer duracion;
    private BigDecimal costo;
}
