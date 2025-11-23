package prueba1.proy1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import prueba1.proy1.dto.Tipo_mantenimientoDto;
import prueba1.proy1.entity.Tipo_mantenimiento;
import prueba1.proy1.mapper.base.BaseMapper;

@Mapper(componentModel = "spring")
public interface Tipo_mantenimientoMapper extends BaseMapper<Tipo_mantenimiento, Tipo_mantenimientoDto> {
    Tipo_mantenimientoMapper mapper = Mappers.getMapper(Tipo_mantenimientoMapper.class);


}
