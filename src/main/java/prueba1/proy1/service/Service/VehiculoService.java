package prueba1.proy1.service.Service;

import org.hibernate.service.spi.ServiceException;
import prueba1.proy1.dto.VehiculoDto;
import prueba1.proy1.entity.Vehiculo;
import prueba1.proy1.service.base.GenericService;

public interface VehiculoService extends GenericService<Vehiculo, VehiculoDto, Long> {
}
