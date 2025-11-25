package prueba1.proy1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import prueba1.proy1.entity.Estado;

import java.util.Optional;

public interface EstadoRepository extends JpaRepository<Estado, Long> {
    Optional<Estado> findByEstado(String estado);


}
