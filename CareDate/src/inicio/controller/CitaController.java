package inicio.controller;

import inicio.Dto.CitaDto;
import inicio.model_SB.CitaSB;
import inicio.model_SB.PacienteSB;
import inicio.model_SB.ClinicaSB;
import inicio.model_SB.MedicoSB;
import inicio.service.CitaService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Eduardo/api")
@RestController
@AllArgsConstructor
public class CitaController {

    private final CitaService citaService;

    @GetMapping("/cita")
    public ResponseEntity<List<CitaDto>> lista() {
        List<CitaSB> list = citaService.getAll();
        if (list == null || list.isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(list.stream().map(c -> CitaDto.builder()
                .idGestionCitas(c.getIdGestionCitas())
                .diaCita(c.getDiaCita() != null ? c.getDiaCita().toString() : null)
                .horarioCita(c.getHorarioCita() != null ? c.getHorarioCita().toString() : null)
                .motivoGeneral(c.getMotivoGeneral())
                .notasMed(c.getNotasMed())
                .idPaciente(c.getPaciente() != null ? c.getPaciente().getId() : null)
                .idClinica(c.getClinica() != null ? c.getClinica().getIdClinica() : null)
                .idMedico(c.getMedico() != null ? c.getMedico().getIdMedico() : null)
                .build()).collect(Collectors.toList()));
    }

    @GetMapping("/cita/{id}")
    public ResponseEntity<CitaDto> getById(@PathVariable Integer id) {
        CitaSB c = citaService.getById(id);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(CitaDto.builder()
                .idGestionCitas(c.getIdGestionCitas())
                .diaCita(c.getDiaCita() != null ? c.getDiaCita().toString() : null)
                .horarioCita(c.getHorarioCita() != null ? c.getHorarioCita().toString() : null)
                .motivoGeneral(c.getMotivoGeneral())
                .notasMed(c.getNotasMed())
                .idPaciente(c.getPaciente() != null ? c.getPaciente().getId() : null)
                .idClinica(c.getClinica() != null ? c.getClinica().getIdClinica() : null)
                .idMedico(c.getMedico() != null ? c.getMedico().getIdMedico() : null)
                .build());
    }

    @PostMapping("/cita")
    public ResponseEntity<CitaDto> save(@RequestBody CitaDto dto) {
        CitaSB entity = CitaSB.builder()
                .diaCita(dto.getDiaCita())
                .horarioCita(dto.getHorarioCita())
                .motivoGeneral(dto.getMotivoGeneral())
                .notasMed(dto.getNotasMed())
                .paciente(PacienteSB.builder().id(dto.getIdPaciente()).build())
                .clinica(ClinicaSB.builder().idClinica(dto.getIdClinica()).build())
                .medico(dto.getIdMedico() != null ? MedicoSB.builder().idMedico(dto.getIdMedico()).build() : null)
                .build();
        CitaSB saved = citaService.save(entity);
        return ResponseEntity.ok(CitaDto.builder()
                .idGestionCitas(saved.getIdGestionCitas())
                .diaCita(saved.getDiaCita() != null ? saved.getDiaCita().toString() : null)
                .horarioCita(saved.getHorarioCita() != null ? saved.getHorarioCita().toString() : null)
                .motivoGeneral(saved.getMotivoGeneral())
                .notasMed(saved.getNotasMed())
                .idPaciente(saved.getPaciente() != null ? saved.getPaciente().getId() : null)
                .idClinica(saved.getClinica() != null ? saved.getClinica().getIdClinica() : null)
                .idMedico(saved.getMedico() != null ? saved.getMedico().getIdMedico() : null)
                .build());
    }

    @DeleteMapping("/cita/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        citaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/cita/{id}")
    public ResponseEntity<CitaDto> update(@PathVariable Integer id, @RequestBody CitaDto dto) {
        CitaSB toUpdate = CitaSB.builder()
                .diaCita(dto.getDiaCita())
                .horarioCita(dto.getHorarioCita())
                .motivoGeneral(dto.getMotivoGeneral())
                .notasMed(dto.getNotasMed())
                .paciente(PacienteSB.builder().id(dto.getIdPaciente()).build())
                .clinica(ClinicaSB.builder().idClinica(dto.getIdClinica()).build())
                .medico(dto.getIdMedico() != null ? MedicoSB.builder().idMedico(dto.getIdMedico()).build() : null)
                .build();
        CitaSB updated = citaService.update(id, toUpdate);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(CitaDto.builder()
                .idGestionCitas(updated.getIdGestionCitas())
                .diaCita(updated.getDiaCita() != null ? updated.getDiaCita().toString() : null)
                .horarioCita(updated.getHorarioCita() != null ? updated.getHorarioCita().toString() : null)
                .motivoGeneral(updated.getMotivoGeneral())
                .notasMed(updated.getNotasMed())
                .idPaciente(updated.getPaciente() != null ? updated.getPaciente().getId() : null)
                .idClinica(updated.getClinica() != null ? updated.getClinica().getIdClinica() : null)
                .idMedico(updated.getMedico() != null ? updated.getMedico().getIdMedico() : null)
                .build());
    }
}

