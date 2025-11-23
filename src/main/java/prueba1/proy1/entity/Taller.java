package prueba1.proy1.entity;


import jakarta.persistence.*;
import lombok.Setter;
import lombok.*;

@Entity
@Table(name="TALLER")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Taller {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=30)
    private String nombre;

    @Column(length=200)
    private String direccion;

    @Column(length=20)
    private String telefono;

    @Column(length=100)
    private String responsable;
}
