package inicio.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CitaDto {
    private Integer citaId;
    private Integer pacienteId;
    private Integer medicoId;
    private String fecha;
    private String hora;
    private String motivo;
    private Integer idGestionCitas;
    private String diaCita;
    private String horarioCita;
    private String motivoGeneral;
    private String notasMed;
    private Integer idPaciente;
    private Integer idClinica;
    private Integer idMedico;
    private String nombreMedico;
}
