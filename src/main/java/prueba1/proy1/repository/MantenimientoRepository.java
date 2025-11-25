package prueba1.proy1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import prueba1.proy1.entity.Mantenimiento;

import java.util.List;

public interface MantenimientoRepository extends JpaRepository<Mantenimiento, Long> {
    @Query("SELECT m FROM Mantenimiento m WHERE m.tipo_mantenimiento.id = :id")
    List<Mantenimiento> findByTipoMantenimientoId(@Param("id") Long id);
}
