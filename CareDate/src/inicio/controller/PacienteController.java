package inicio.controller;

import inicio.Dto.PacienteDto;
import inicio.model_SB.PacienteSB;
import inicio.service.PacienteService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Eduardo/api")
@RestController
@AllArgsConstructor
public class PacienteController {

    private final PacienteService pacienteService;

    @GetMapping("/paciente")
    public ResponseEntity<List<PacienteDto>> lista() {
        List<PacienteSB> pacientes = pacienteService.getAll();
        if (pacientes == null || pacientes.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(
                pacientes.stream()
                        .map(p -> PacienteDto.builder()
                                .pacienteId(p.getId())
                                .nombre(p.getNombre())
                                .usuario(p.getUsuario())
                                .password(p.getPassword())
                                .aPaterno(p.getAPaterno())
                                .aMaterno(p.getAMaterno())
                                .curp(p.getCurp())
                                .fechaNac(p.getFechaNac() != null ? p.getFechaNac().toString() : null)
                                .sexo(p.getSexo() != null ? p.getSexo().toString() : null)
                                .emailPaciente(p.getEmailPaciente())
                                .build())
                        .collect(Collectors.toList())
        );
    }

    @GetMapping("/paciente/{id}")
    public ResponseEntity<PacienteDto> getById(@PathVariable Integer id) {
        PacienteSB p = pacienteService.getById(id);
        if (p == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(PacienteDto.builder()
                .pacienteId(p.getId())
                .nombre(p.getNombre())
                .usuario(p.getUsuario())
                .password(p.getPassword())
                .aPaterno(p.getAPaterno())
                .aMaterno(p.getAMaterno())
                .curp(p.getCurp())
                .fechaNac(p.getFechaNac() != null ? p.getFechaNac().toString() : null)
                .sexo(p.getSexo() != null ? p.getSexo().toString() : null)
                .emailPaciente(p.getEmailPaciente())
                .build());
    }

    @PostMapping("/paciente")
    public ResponseEntity<PacienteDto> save(@RequestBody PacienteDto dto) {
        PacienteSB entity = PacienteSB.builder()
                .nombre(dto.getNombre())
                .usuario(dto.getUsuario())
                .password(dto.getPassword())
                .aPaterno(dto.getAPaterno())
                .aMaterno(dto.getAMaterno())
                .curp(dto.getCurp())
                .emailPaciente(dto.getEmailPaciente())
                .build();
        PacienteSB saved = pacienteService.save(entity);
        return ResponseEntity.ok(PacienteDto.builder()
                .pacienteId(saved.getId())
                .nombre(saved.getNombre())
                .usuario(saved.getUsuario())
                .emailPaciente(saved.getEmailPaciente())
                .build());
    }

    @DeleteMapping("/paciente/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        pacienteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/paciente/{id}")
    public ResponseEntity<PacienteDto> update(@PathVariable Integer id, @RequestBody PacienteDto dto) {
        PacienteSB toUpdate = PacienteSB.builder()
                .nombre(dto.getNombre())
                .usuario(dto.getUsuario())
                .password(dto.getPassword())
                .aPaterno(dto.getAPaterno())
                .aMaterno(dto.getAMaterno())
                .curp(dto.getCurp())
                .emailPaciente(dto.getEmailPaciente())
                .build();
        PacienteSB updated = pacienteService.update(id, toUpdate);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(PacienteDto.builder()
                .pacienteId(updated.getId())
                .nombre(updated.getNombre())
                .usuario(updated.getUsuario())
                .emailPaciente(updated.getEmailPaciente())
                .build());
    }
}

