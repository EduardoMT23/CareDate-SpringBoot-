package inicio.controller;

import inicio.Dto.DireccionDto;
import inicio.model_SB.DireccionClinSB;
import inicio.service.DireccionClinService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/direccion")
@AllArgsConstructor
public class DireccionClinController {

    private final DireccionClinService service;

    @PostMapping
    public ResponseEntity<DireccionDto> save(@RequestBody DireccionDto dto) {
        DireccionDto saved = service.save(dto);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<DireccionClinSB>> getAll() {
        List<DireccionClinSB> lista = service.getAll();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DireccionClinSB> getById(@PathVariable Integer id) {
        DireccionClinSB d = service.getById(id);
        if (d == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(d);
    }
}