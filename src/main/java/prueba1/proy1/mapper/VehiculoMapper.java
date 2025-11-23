package prueba1.proy1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import prueba1.proy1.dto.VehiculoDto;
import prueba1.proy1.entity.Vehiculo;
import prueba1.proy1.mapper.base.BaseMapper;

@Mapper(componentModel = "spring")
public interface VehiculoMapper extends BaseMapper<Vehiculo, VehiculoDto> {

    // DTO → Entity
    @Mapping(target = "estado", ignore = true)  // evitar convertir Long → Estado
    Vehiculo toEntity(VehiculoDto dto);

    // Entity → DTO
    @Mapping(source = "estado.id", target = "estadoid")

    @Mapping(source = "estado.estado", target = "estado")
    VehiculoDto toDTO(Vehiculo entity);
}
