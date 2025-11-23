package prueba1.proy1.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import prueba1.proy1.controller.error.ResourceNotFoundException;
import prueba1.proy1.dto.EstadoDto;
import prueba1.proy1.entity.Estado;
import prueba1.proy1.mapper.EstadoMapper;
import prueba1.proy1.repository.EstadoRepository;
import prueba1.proy1.service.Service.EstadoService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EstadoServiceImpl implements EstadoService {

    private final EstadoRepository estadoRepository;
    private final EstadoMapper estadoMapper;

    @Override
    public EstadoDto create(EstadoDto estadoDTO) throws ServiceException {
        try {
            Estado estado = estadoMapper.toEntity(estadoDTO);
            Estado guardado = estadoRepository.save(estado);
            return estadoMapper.toDTO(guardado);
        } catch (Exception e) {
            log.error("Error al crear el estado", e);
            throw new ServiceException("Error al crear el estado", e);
        }
    }

    @Override
    public EstadoDto read(Long id) throws ServiceException {
        try {
            Estado estado = estadoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Estado con id " + id + " no encontrado"));
            return estadoMapper.toDTO(estado);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al leer el estado con id " + id, e);
        }
    }

    @Override
    public EstadoDto update(Long id, EstadoDto dto) throws ServiceException {
        try {
            Estado estado = estadoRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Estado con id " + id + " no encontrado"));

            estado.setEstado(dto.getEstado());

            Estado actualizado = estadoRepository.save(estado);
            return estadoMapper.toDTO(actualizado);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el estado con id " + id, e);
        }
    }

    @Override
    public void delete(Long id) throws ServiceException {
        try {
            if (!estadoRepository.existsById(id)) {
                throw new ResourceNotFoundException("Estado con id " + id + " no encontrado");
            }
            estadoRepository.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el estado con id " + id, e);
        }
    }

    @Override
    public List<EstadoDto> listAll() throws ServiceException {
        try {
            return estadoMapper.toDTOList(estadoRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar estados", e);
        }
    }

}
