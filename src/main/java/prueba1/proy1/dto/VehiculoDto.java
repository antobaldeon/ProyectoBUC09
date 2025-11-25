package prueba1.proy1.dto;


import jakarta.persistence.*;
import lombok.*;
import prueba1.proy1.entity.Estado;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehiculoDto {

        private Long id;
        private String placa;
        private String modelo;
        private Integer anio;
        private String volumen;
        private Long estadoid;
        private String estado;
}
