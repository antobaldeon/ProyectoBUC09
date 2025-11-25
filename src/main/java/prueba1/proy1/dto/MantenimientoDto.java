package prueba1.proy1.dto;


import jakarta.persistence.*;
import lombok.*;
import prueba1.proy1.entity.Taller;
import prueba1.proy1.entity.Tipo_mantenimiento;
import prueba1.proy1.entity.Vehiculo;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class MantenimientoDto {

    private Long id;
    private java.sql.Date fechaInicio;
    private java.time.LocalDate proximoMant;
    private java.sql.Date fecha_fin;
    private String detalles;
    private String detalle2;
    private Long vehiculo;
    private String placa;
    private String marca;
    private String modelo;
    private String estado;
    private Long tipo_mantenimiento;

    private String nombre;

    private Long taller;


}
