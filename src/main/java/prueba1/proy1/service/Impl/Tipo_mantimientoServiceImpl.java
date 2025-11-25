package prueba1.proy1.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import prueba1.proy1.controller.error.ResourceNotFoundException;
import prueba1.proy1.dto.Tipo_mantenimientoDto;
import prueba1.proy1.entity.Estado;
import prueba1.proy1.entity.Mantenimiento;
import prueba1.proy1.entity.Tipo_mantenimiento;
import prueba1.proy1.entity.Vehiculo;
import prueba1.proy1.mapper.Tipo_mantenimientoMapper;
import prueba1.proy1.repository.EstadoRepository;
import prueba1.proy1.repository.MantenimientoRepository;
import prueba1.proy1.repository.Tipo_mantenimientoRepository;
import prueba1.proy1.repository.VehiculoRepository;
import prueba1.proy1.service.Service.Tipo_mantenimientoService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class Tipo_mantimientoServiceImpl implements Tipo_mantenimientoService {


    private final Tipo_mantenimientoRepository tipoMantenimientoRepository;
    private final Tipo_mantenimientoMapper tipoMantenimientoMapper;
    private final MantenimientoRepository mantenimientoRepository;
    private final VehiculoRepository vehiculoRepository;
    private final EstadoRepository estadoRepository;


    @Override
    public Tipo_mantenimientoDto create(Tipo_mantenimientoDto dto) throws ServiceException {
        try {
            Tipo_mantenimiento entity = tipoMantenimientoMapper.toEntity(dto);
            Tipo_mantenimiento guardado = tipoMantenimientoRepository.save(entity);
            return tipoMantenimientoMapper.toDTO(guardado);
        } catch (Exception e) {
            log.error("Error al crear el tipo mantenimiento", e);
            throw new ServiceException("Error al crear el tipo mantenimiento", e);
        }
    }

    @Override
    public Tipo_mantenimientoDto read(Long id) throws ServiceException {
        try {
            Tipo_mantenimiento entity = tipoMantenimientoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Tipo mantenimiento con id " + id + " no encontrado"));
            return tipoMantenimientoMapper.toDTO(entity);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al leer el tipo mantenimiento con id " + id, e);
        }
    }

    @Override
    @Transactional
    public Tipo_mantenimientoDto update(Long id, Tipo_mantenimientoDto dto) throws ServiceException {
        try {
            // 1. Buscar el tipo
            Tipo_mantenimiento entity = tipoMantenimientoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Tipo mantenimiento con id " + id + " no encontrado"));

            // 2. Actualizar datos del tipo
            entity.setNombre(dto.getNombre());
            entity.setDescripcion(dto.getDescripcion());
            entity.setDuracion(dto.getDuracion());
            entity.setCosto(dto.getCosto());

            // 3. Guardar cambios del tipo
            Tipo_mantenimiento actualizado = tipoMantenimientoRepository.save(entity);

            // 4. Buscar todos los mantenimientos asociados a este tipo
            List<Mantenimiento> mantenimientos = mantenimientoRepository.findByTipoMantenimientoId(id);

            // 5. Actualizar estado del VEHÍCULO vinculado a cada mantenimiento
            for (Mantenimiento m : mantenimientos) {

                Vehiculo vehiculo = m.getVehiculo(); // obtener vehículo del mantenimiento

                if (vehiculo != null) {

                    // Buscar el estado "En mantenimiento"
                    Estado estadoMantenimiento =
                            estadoRepository.findByEstado("En mantenimiento")
                                    .orElseThrow(() -> new RuntimeException("Estado no encontrado"));

                    // Asignar al vehículo
                    vehiculo.setEstado(estadoMantenimiento);

                    // Guardar cambio
                    vehiculoRepository.save(vehiculo);
                }
            }



            return tipoMantenimientoMapper.toDTO(actualizado);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el tipo mantenimiento con id " + id, e);
        }
    }



    @Override
    public void delete(Long id) throws ServiceException {
        try {
            if (!tipoMantenimientoRepository.existsById(id)) {
                throw new ResourceNotFoundException("Tipo mantenimiento con id " + id + " no encontrado");
            }
            tipoMantenimientoRepository.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el tipo mantenimiento con id " + id, e);
        }
    }

    @Override
    public List<Tipo_mantenimientoDto> listAll() throws ServiceException {
        try {
            return tipoMantenimientoMapper.toDTOList(tipoMantenimientoRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar tipos mantenimiento", e);
        }
    }

}
