package prueba1.proy1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import prueba1.proy1.dto.EstadoDto;
import prueba1.proy1.entity.Estado;
import prueba1.proy1.mapper.base.BaseMapper;

@Mapper(componentModel = "spring")
public interface EstadoMapper extends BaseMapper<Estado, EstadoDto>{
    EstadoMapper mapper = Mappers.getMapper(EstadoMapper.class);
}
