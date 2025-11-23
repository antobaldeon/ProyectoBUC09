package prueba1.proy1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import prueba1.proy1.dto.TallerDto;
import prueba1.proy1.entity.Taller;
import prueba1.proy1.mapper.base.BaseMapper;

@Mapper(componentModel = "spring")
public interface TallerMapper extends BaseMapper<Taller, TallerDto> {
    TallerMapper mapper = Mappers.getMapper(TallerMapper.class);
}
