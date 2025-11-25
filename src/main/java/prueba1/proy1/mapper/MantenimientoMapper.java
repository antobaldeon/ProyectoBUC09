package prueba1.proy1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import prueba1.proy1.dto.MantenimientoDto;
import prueba1.proy1.entity.Estado;
import prueba1.proy1.entity.Mantenimiento;
import prueba1.proy1.mapper.base.BaseMapper;

@Mapper(componentModel = "spring")
public interface MantenimientoMapper extends BaseMapper<Mantenimiento, MantenimientoDto> {

    default String map(Estado estado) {
        return estado != null ? estado.getEstado() : null;
    }

    // DTO → Entity
    @Mapping(target = "vehiculo", ignore = true)
    @Mapping(target = "tipo_mantenimiento", ignore = true)
    @Mapping(target = "taller", ignore = true)
    Mantenimiento toEntity(MantenimientoDto dto);

    // Entity → DTO
    @Mapping(source = "vehiculo.id", target = "vehiculo")

    @Mapping(source = "tipo_mantenimiento.id", target = "tipo_mantenimiento")
    @Mapping(source = "taller.id", target = "taller")

    // Datos extra desde Vehiculo
    @Mapping(source = "vehiculo.placa", target = "placa")
    @Mapping(source = "vehiculo.estado", target = "estado")
    @Mapping(target = "marca", source = "vehiculo.marca")
    @Mapping(target = "modelo", source = "vehiculo.modelo")
    @Mapping(source = "tipo_mantenimiento.nombre", target = "nombre")
    MantenimientoDto toDTO(Mantenimiento entity);
}
