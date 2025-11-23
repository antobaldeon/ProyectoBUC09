package prueba1.proy1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import prueba1.proy1.entity.Mantenimiento;

public interface MantenimientoRepository extends JpaRepository<Mantenimiento, Long> {
}
