package prueba1.proy1.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="VEHICULO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehiculo {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true, length=7)
    private String placa;

    @Column(length=100)
    private String modelo;

    @Column(length = 100)
    private String marca;

    @Column()
    private Integer anio;

    @Column(length=50)
    private String volumen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_ESTADO", nullable = false)
    private Estado estado;
}
