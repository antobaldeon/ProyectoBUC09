package prueba1.proy1.controller.general;


import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import prueba1.proy1.dto.TallerDto;
import prueba1.proy1.service.Service.TallerService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/taller")
@CrossOrigin(origins = "http://localhost:4200")
public class TallerController {
    private final TallerService tallerService;

    @GetMapping
    public ResponseEntity<List<TallerDto>> listAll() throws ServiceException {
        return ResponseEntity.ok(tallerService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TallerDto> read(@PathVariable Long id) throws ServiceException {
        TallerDto dto = tallerService.read(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<TallerDto> create(@RequestBody TallerDto tallerDTO) throws ServiceException {
        TallerDto created = tallerService.create(tallerDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TallerDto> update(@PathVariable Long id, @RequestBody TallerDto tallerDTO) throws ServiceException {
        TallerDto updated = tallerService.update(id, tallerDTO);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) throws ServiceException {
        tallerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
