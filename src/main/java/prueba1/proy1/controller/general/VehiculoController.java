package prueba1.proy1.controller.general;


import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prueba1.proy1.dto.VehiculoDto;
import prueba1.proy1.service.Service.VehiculoService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/vehiculo")
@CrossOrigin(origins = "http://localhost:4200")
public class VehiculoController {


    private final VehiculoService vehiculoService;

    @GetMapping
    public ResponseEntity<List<VehiculoDto>> listAll() throws ServiceException {
        return ResponseEntity.ok(vehiculoService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<VehiculoDto> read(@PathVariable Long id) throws ServiceException {
        VehiculoDto dto = vehiculoService.read(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<VehiculoDto> create(@RequestBody VehiculoDto vehiculoDTO) throws ServiceException {
        VehiculoDto created = vehiculoService.create(vehiculoDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VehiculoDto> update(@PathVariable Long id, @RequestBody VehiculoDto vehiculoDTO) throws ServiceException {
        VehiculoDto updated = vehiculoService.update(id, vehiculoDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        vehiculoService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
