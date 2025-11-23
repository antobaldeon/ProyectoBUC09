package prueba1.proy1.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="MANTENIMIENTO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mantenimiento {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_VEHICULO", nullable = false)
    private Vehiculo vehiculo;

    @Column(nullable=false)
    private java.sql.Date fechaInicio;

    @Column(nullable=false)
    private java.sql.Date fecha_fin;

    @Column()
    private java.time.LocalDate proximoMant;

    @Column(length=100)
    private String detalles;

    @Column(length=100)
    private String detalle2;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_TIPOMANTENIMIENTO", nullable = false)
    private Tipo_mantenimiento tipo_mantenimiento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_TALLER", nullable = false)
    private Taller taller;


}
