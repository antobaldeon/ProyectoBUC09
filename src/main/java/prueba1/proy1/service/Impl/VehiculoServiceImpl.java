package prueba1.proy1.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import prueba1.proy1.controller.error.ResourceNotFoundException;
import prueba1.proy1.dto.VehiculoDto;
import prueba1.proy1.entity.Estado;
import prueba1.proy1.entity.Vehiculo;
import prueba1.proy1.mapper.VehiculoMapper;
import prueba1.proy1.repository.EstadoRepository;
import prueba1.proy1.repository.VehiculoRepository;
import prueba1.proy1.service.Service.VehiculoService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehiculoServiceImpl implements VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final EstadoRepository estadoRepository;
    private final VehiculoMapper vehiculoMapper;

    @Override
    public VehiculoDto create(VehiculoDto vehiculoDTO) throws ServiceException {
        try {
            // Relación con Estado
            Estado estado = estadoRepository.getById(vehiculoDTO.getEstadoid());

            Vehiculo vehiculo = vehiculoMapper.toEntity(vehiculoDTO);
            vehiculo.setEstado(estado);

            Vehiculo nuevo = vehiculoRepository.save(vehiculo);
            nuevo.setEstado(estado);

            return vehiculoMapper.toDTO(nuevo);
        } catch (Exception e) {
            log.error("Error al crear vehículo", e);
            throw new ServiceException("Error al crear vehículo", e);
        }
    }

    @Override
    public VehiculoDto read(Long id) throws ServiceException {
        try {
            Vehiculo vehiculo = vehiculoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Vehículo con id " + id + " no encontrado"));
            return vehiculoMapper.toDTO(vehiculo);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al leer el vehículo con id " + id, e);
        }
    }

    @Override
    public VehiculoDto update(Long id, VehiculoDto vehiculoDTO) throws ServiceException {
        try {
            Vehiculo vehiculo = vehiculoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Vehículo con id " + id + " no encontrado"));

            vehiculo.setPlaca(vehiculoDTO.getPlaca());
            vehiculo.setModelo(vehiculoDTO.getModelo());
            vehiculo.setAnio(vehiculoDTO.getAnio());
            vehiculo.setVolumen(vehiculoDTO.getVolumen());

            if (vehiculoDTO.getEstadoid() != null) {
                Estado estado = estadoRepository.getById(vehiculoDTO.getEstadoid());
                vehiculo.setEstado(estado);
            }

            Vehiculo actualizado = vehiculoRepository.save(vehiculo);
            return vehiculoMapper.toDTO(actualizado);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar vehículo con id " + id, e);
        }
    }

    @Override
    public void delete(Long id) throws ServiceException {
        try {
            if (!vehiculoRepository.existsById(id)) {
                throw new ResourceNotFoundException("Vehículo con id " + id + " no encontrado");
            }
            vehiculoRepository.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar vehículo con id " + id, e);
        }
    }

    @Override
    public List<VehiculoDto> listAll() throws ServiceException {
        try {
            List<Vehiculo> vehiculos = vehiculoRepository.findAll();
            return vehiculoMapper.toDTOList(vehiculos);
        } catch (Exception e) {
            throw new ServiceException("Error al listar vehículos", e);
        }
    }

}
