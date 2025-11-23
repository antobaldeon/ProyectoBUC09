package prueba1.proy1.entity;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name="TIPO_MANTENIMIENTO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tipo_mantenimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=30)
    private String nombre;

    @Column(length=300)
    private String descripcion;

    @Column()
    private Integer duracion;

    @Column()
    private BigDecimal costo;
}
