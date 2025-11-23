package prueba1.proy1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import prueba1.proy1.entity.Taller;

public interface TallerRepository extends JpaRepository<Taller, Long> {
}
