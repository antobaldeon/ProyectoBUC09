package prueba1.proy1.dto;


import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstadoDto {
    private Long id;
    private String estado;
}


