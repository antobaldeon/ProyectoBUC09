package prueba1.proy1.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import prueba1.proy1.controller.error.ResourceNotFoundException;
import prueba1.proy1.dto.MantenimientoDto;
import prueba1.proy1.entity.*;
import prueba1.proy1.mapper.MantenimientoMapper;
import prueba1.proy1.repository.*;
import prueba1.proy1.service.Service.MantenimientoService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MantenimientoServiceImpl implements MantenimientoService {


    private final MantenimientoRepository mantenimientoRepository;
    private final VehiculoRepository vehiculoRepository;
    private final Tipo_mantenimientoRepository tipoMantenimientoRepository;
    private final TallerRepository tallerRepository;
    private final MantenimientoMapper mantenimientoMapper;
    private final EstadoRepository  estadoRepository;

    @Override
    public MantenimientoDto create(MantenimientoDto mantenimientoDTO) throws ServiceException {

        try {
            Vehiculo vehiculo = vehiculoRepository.getById(mantenimientoDTO.getVehiculo());
            Tipo_mantenimiento tipo = tipoMantenimientoRepository.getById(mantenimientoDTO.getTipo_mantenimiento());
            Taller taller = tallerRepository.getById(mantenimientoDTO.getTaller());



            Mantenimiento mant = mantenimientoMapper.toEntity(mantenimientoDTO);
            mant.setVehiculo(vehiculo);
            mant.setTipo_mantenimiento(tipo);
            mant.setTaller(taller);

            if (mant.getFecha_fin() != null) {
                mant.setProximoMant(mant.getFecha_fin().toLocalDate().plusMonths(3));
            }


            Mantenimiento nuevo = mantenimientoRepository.save(mant);

            return mantenimientoMapper.toDTO(nuevo);

        } catch (Exception e) {
            log.error("Error al crear mantenimiento", e);
            throw new ServiceException("Error al crear mantenimiento", e);
        }
    }

    @Override
    public MantenimientoDto read(Long id) throws ServiceException {
        try {
            Mantenimiento mant = mantenimientoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Mantenimiento con id " + id + " no encontrado"));

            return mantenimientoMapper.toDTO(mant);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al leer mantenimiento con id " + id, e);
        }
    }

    @Override
    public MantenimientoDto update(Long id, MantenimientoDto mantenimientoDTO) throws ServiceException {
        try {

            Mantenimiento mant = mantenimientoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Mantenimiento con id " + id + " no encontrado"));

            // ====== Actualizar campos del mantenimiento ======
            mant.setFechaInicio(mantenimientoDTO.getFechaInicio());
            mant.setFecha_fin(mantenimientoDTO.getFecha_fin());
            mant.setProximoMant(mantenimientoDTO.getProximoMant());
            mant.setDetalles(mantenimientoDTO.getDetalles());
            mant.setDetalle2(mantenimientoDTO.getDetalle2());

            // Si se edita fecha_fin -> recalculo del próximo mantenimiento
            if (mantenimientoDTO.getFecha_fin() != null) {
                mant.setFecha_fin(mantenimientoDTO.getFecha_fin());
                mant.setProximoMant(mantenimientoDTO.getFecha_fin().toLocalDate().plusMonths(3));
            }

            if (mantenimientoDTO.getVehiculo() != null) {
                mant.setVehiculo(vehiculoRepository.getById(mantenimientoDTO.getVehiculo()));
            }

            if (mantenimientoDTO.getTipo_mantenimiento() != null) {
                mant.setTipo_mantenimiento(tipoMantenimientoRepository.getById(mantenimientoDTO.getTipo_mantenimiento()));
            }

            if (mantenimientoDTO.getTaller() != null) {
                mant.setTaller(tallerRepository.getById(mantenimientoDTO.getTaller()));
            }

            // ====== Guardar mantenimiento ======
            Mantenimiento actualizado = mantenimientoRepository.save(mant);

            // ====== CAMBIO AUTOMÁTICO DE ESTADO DEL VEHÍCULO ======
            // ====== CAMBIO AUTOMÁTICO DE ESTADO DEL VEHÍCULO ======
            Vehiculo vehiculo = actualizado.getVehiculo();

            if (vehiculo != null) {

                // Si tiene FECHA FIN → Vehículo Disponible/Activo
                if (actualizado.getFecha_fin() != null) {

                    Estado estadoActivo = estadoRepository.findByEstado("Activo")
                            .orElseThrow(() -> new RuntimeException("Estado 'Activo' no encontrado"));

                    vehiculo.setEstado(estadoActivo);
                }
                // Si NO tiene fecha_fin PERO el tipo es Correctivo → En mantenimiento
                else if (
                        actualizado.getTipo_mantenimiento() != null &&
                                actualizado.getTipo_mantenimiento().getId() == 2
                ) {

                    Estado estadoMantenimiento = estadoRepository.findByEstado("En mantenimiento")
                            .orElseThrow(() -> new RuntimeException("Estado 'En mantenimiento' no encontrado"));

                    vehiculo.setEstado(estadoMantenimiento);
                }

                vehiculoRepository.save(vehiculo);
            }


            return mantenimientoMapper.toDTO(actualizado);

        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar mantenimiento con id " + id, e);
        }
    }

    @Override
    public void delete(Long id) throws ServiceException {
        try {
            if (!mantenimientoRepository.existsById(id)) {
                throw new ResourceNotFoundException("Mantenimiento con id " + id + " no encontrado");
            }
            mantenimientoRepository.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar mantenimiento con id " + id, e);
        }
    }

    @Override
    public List<MantenimientoDto> listAll() throws ServiceException {
        try {
            List<Mantenimiento> lista = mantenimientoRepository.findAll();
            return mantenimientoMapper.toDTOList(lista);
        } catch (Exception e) {
            throw new ServiceException("Error al listar mantenimientos", e);
        }
    }


}
