package prueba1.proy1.controller.general;


import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prueba1.proy1.dto.Tipo_mantenimientoDto;
import prueba1.proy1.service.Service.Tipo_mantenimientoService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/tipomant")
@CrossOrigin(origins = "http://localhost:4200")
public class Tipo_mantenimientoController {
    private final Tipo_mantenimientoService tipo_mantenimientoService;

    @GetMapping
    public ResponseEntity<List<Tipo_mantenimientoDto>> listAll() throws ServiceException {
        return ResponseEntity.ok(tipo_mantenimientoService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tipo_mantenimientoDto> read(@PathVariable Long id) throws ServiceException {
        Tipo_mantenimientoDto dto = tipo_mantenimientoService.read(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<Tipo_mantenimientoDto> create(@RequestBody Tipo_mantenimientoDto tipoDTO) throws ServiceException {
        Tipo_mantenimientoDto created = tipo_mantenimientoService.create(tipoDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tipo_mantenimientoDto> update(@PathVariable Long id, @RequestBody Tipo_mantenimientoDto tipoDTO) throws ServiceException {
        Tipo_mantenimientoDto updated = tipo_mantenimientoService.update(id, tipoDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        tipo_mantenimientoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
