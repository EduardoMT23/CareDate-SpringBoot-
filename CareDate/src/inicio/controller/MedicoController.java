package inicio.controller;

import inicio.Dto.MedicoDto;
import inicio.model_SB.MedicoSB;
import inicio.service.MedicoService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Eduardo/api")
@RestController
@AllArgsConstructor
public class MedicoController {

    private final MedicoService medicoService;

    @GetMapping("/medico")
    public ResponseEntity<List<MedicoDto>> lista() {
        List<MedicoSB> medicos = medicoService.getAll();
        if (medicos == null || medicos.isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(medicos.stream()
                .map(m -> MedicoDto.builder()
                        .medicoId(m.getIdMedico()) // o getId() si tu modelo usa id
                        .nombre(m.getNombre())
                        .apellido(m.getApellido())
                        .email(m.getEmail())
                        .especialidad(m.getEspecialidad())
                        .build())
                .collect(Collectors.toList()));
    }

    @GetMapping("/medico/{id}")
    public ResponseEntity<MedicoDto> getById(@PathVariable Integer id) {
        MedicoSB m = medicoService.getById(id);
        if (m == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(MedicoDto.builder()
                .medicoId(m.getIdMedico())
                .nombre(m.getNombre())
                .apellido(m.getApellido())
                .email(m.getEmail())
                .especialidad(m.getEspecialidad())
                .build());
    }

    @PostMapping("/medico")
    public ResponseEntity<MedicoDto> save(@RequestBody MedicoDto dto) {
        MedicoSB entity = MedicoSB.builder()
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .cedulaProfesional(dto.getCedulaProfesional())
                .telefono(dto.getTelefono())
                .fechaNac(dto.getFechaNacimiento())
                .especialidad(dto.getEspecialidad())
                .build();
        MedicoSB saved = medicoService.save(entity);
        return ResponseEntity.ok(MedicoDto.builder()
                .medicoId(saved.getIdMedico())
                .nombre(saved.getNombre())
                .apellido(saved.getApellido())
                .email(saved.getEmail())
                .especialidad(saved.getEspecialidad())
                .build());
    }

    @DeleteMapping("/medico/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        medicoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/medico/{id}")
    public ResponseEntity<MedicoDto> update(@PathVariable Integer id, @RequestBody MedicoDto dto) {
        MedicoSB toUpdate = MedicoSB.builder()
                .nombre(dto.getNombre())
                .apellido(dto.getApellido())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .cedulaProfesional(dto.getCedulaProfesional())
                .telefono(dto.getTelefono())
                .fechaNac(dto.getFechaNacimiento())
                .especialidad(dto.getEspecialidad())
                .build();
        MedicoSB updated = medicoService.update(id, toUpdate);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(MedicoDto.builder()
                .medicoId(updated.getIdMedico())
                .nombre(updated.getNombre())
                .apellido(updated.getApellido())
                .email(updated.getEmail())
                .especialidad(updated.getEspecialidad())
                .build());
    }
}
