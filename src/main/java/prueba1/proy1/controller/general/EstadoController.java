package prueba1.proy1.controller.general;


import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prueba1.proy1.dto.EstadoDto;
import prueba1.proy1.service.Service.EstadoService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/estado")
@CrossOrigin(origins = "http://localhost:4200")
public class EstadoController {

    private final EstadoService estadoService;
    @GetMapping
    public ResponseEntity<List<EstadoDto>> listAll() throws ServiceException {
        return ResponseEntity.ok(estadoService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstadoDto> read(@PathVariable Long id) throws ServiceException {
        EstadoDto dto = estadoService.read(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<EstadoDto> create(@RequestBody EstadoDto estadoDTO) throws ServiceException {
        EstadoDto created = estadoService.create(estadoDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstadoDto> update(@PathVariable Long id, @RequestBody EstadoDto estadoDTO) throws ServiceException {
        EstadoDto updated = estadoService.update(id, estadoDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        estadoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
