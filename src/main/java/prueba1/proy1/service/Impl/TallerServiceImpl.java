package prueba1.proy1.service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.service.spi.ServiceException;
import org.springframework.stereotype.Service;
import prueba1.proy1.controller.error.ResourceNotFoundException;
import prueba1.proy1.dto.TallerDto;
import prueba1.proy1.entity.Taller;
import prueba1.proy1.mapper.TallerMapper;
import prueba1.proy1.repository.TallerRepository;
import prueba1.proy1.service.Service.TallerService;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TallerServiceImpl implements TallerService {

    private final TallerRepository tallerRepository;
    private final TallerMapper tallerMapper;

    @Override
    public TallerDto create(TallerDto dto) throws ServiceException {
        try {
            Taller taller = tallerMapper.toEntity(dto);
            Taller guardado = tallerRepository.save(taller);
            return tallerMapper.toDTO(guardado);
        } catch (Exception e) {
            log.error("Error al crear el taller", e);
            throw new ServiceException("Error al crear el taller", e);
        }
    }

    @Override
    public TallerDto read(Long id) throws ServiceException {
        try {
            Taller taller = tallerRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Taller con id " + id + " no encontrado"));
            return tallerMapper.toDTO(taller);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al leer el taller con id " + id, e);
        }
    }

    @Override
    public TallerDto update(Long id, TallerDto dto) throws ServiceException {
        try {
            Taller taller = tallerRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Taller con id " + id + " no encontrado"));

            taller.setNombre(dto.getNombre());
            taller.setTelefono(dto.getTelefono());
            taller.setResponsable(dto.getResponsable());

            Taller actualizado = tallerRepository.save(taller);
            return tallerMapper.toDTO(actualizado);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al actualizar el taller con id " + id, e);
        }
    }

    @Override
    public void delete(Long id) throws ServiceException {
        try {
            if (!tallerRepository.existsById(id)) {
                throw new ResourceNotFoundException("Taller con id " + id + " no encontrado");
            }
            tallerRepository.deleteById(id);
        } catch (ResourceNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException("Error al eliminar el taller con id " + id, e);
        }
    }

    @Override
    public List<TallerDto> listAll() throws ServiceException {
        try {
            return tallerMapper.toDTOList(tallerRepository.findAll());
        } catch (Exception e) {
            throw new ServiceException("Error al listar talleres", e);
        }
    }
}
