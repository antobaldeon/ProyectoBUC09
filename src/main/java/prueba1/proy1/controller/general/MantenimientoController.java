package prueba1.proy1.controller.general;

import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prueba1.proy1.dto.MantenimientoDto;
import prueba1.proy1.service.Service.MantenimientoService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/mantenimiento")
@CrossOrigin(origins = "http://localhost:4200")
public class MantenimientoController {

    private final MantenimientoService mantenimientoService;

    @GetMapping
    public ResponseEntity<List<MantenimientoDto>> listAll() throws ServiceException {
        return ResponseEntity.ok(mantenimientoService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MantenimientoDto> read(@PathVariable Long id) throws ServiceException {
        MantenimientoDto dto = mantenimientoService.read(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<MantenimientoDto> create(@RequestBody MantenimientoDto mantenimientoDTO) throws ServiceException {
        MantenimientoDto created = mantenimientoService.create(mantenimientoDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MantenimientoDto> update(@PathVariable Long id, @RequestBody MantenimientoDto mantenimientoDTO) throws ServiceException {
        MantenimientoDto updated = mantenimientoService.update(id, mantenimientoDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        mantenimientoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
