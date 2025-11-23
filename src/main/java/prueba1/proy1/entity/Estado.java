package prueba1.proy1.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="ESTADO")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Estado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String estado;
}
