package prueba1.proy1.dto;


import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TallerDto {

    private Long id;
    private String nombre;
    private String telefono;
    private String responsable;

}
