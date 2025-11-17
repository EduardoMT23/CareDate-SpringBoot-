package inicio.controller;

import inicio.Dto.ClinicaDto;
import inicio.model_SB.ClinicaSB;
import inicio.model_SB.DireccionClinSB;
import inicio.service.ClinicaService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Eduardo/api")
@RestController
@AllArgsConstructor
public class ClinicaController {

    private final ClinicaService clinicaService;

    @GetMapping("/clinica")
    public ResponseEntity<List<ClinicaDto>> lista() {
        List<ClinicaSB> list = clinicaService.getAll();
        if (list == null || list.isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(list.stream()
                .map(c -> ClinicaDto.builder()
                        .clinicaId(c.getIdClinica())
                        .direccionId(c.getDireccionClin() != null ? c.getDireccionClin().getIdDireccionClin() : null)
                        .build())
                .collect(Collectors.toList()));
    }

    @GetMapping("/clinica/{id}")
    public ResponseEntity<ClinicaDto> getById(@PathVariable Integer id) {
        ClinicaSB c = clinicaService.getById(id);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(ClinicaDto.builder()
                .clinicaId(c.getIdClinica())
                .direccionId(c.getDireccionClin() != null ? c.getDireccionClin().getIdDireccionClin() : null)
                .build());
    }

    @PostMapping("/clinica")
    public ResponseEntity<ClinicaDto> save(@RequestBody ClinicaDto dto) {
        ClinicaSB entity = ClinicaSB.builder()
                .direccionClin(DireccionClinSB.builder().idDireccionClin(dto.getDireccionId()).build())
                .build();
        ClinicaSB saved = clinicaService.save(entity);
        return ResponseEntity.ok(ClinicaDto.builder()
                .clinicaId(saved.getIdClinica())
                .direccionId(saved.getDireccionClin() != null ? saved.getDireccionClin().getIdDireccionClin() : null)
                .build());
    }

    @DeleteMapping("/clinica/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        clinicaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/clinica/{id}")
    public ResponseEntity<ClinicaDto> update(@PathVariable Integer id, @RequestBody ClinicaDto dto) {
        ClinicaSB toUpdate = ClinicaSB.builder()
                .direccionClin(DireccionClinSB.builder().idDireccionClin(dto.getDireccionId()).build())
                .build();
        ClinicaSB updated = clinicaService.update(id, toUpdate);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(ClinicaDto.builder()
                .clinicaId(updated.getIdClinica())
                .direccionId(updated.getDireccionClin() != null ? updated.getDireccionClin().getIdDireccionClin() : null)
                .build());
    }
}

