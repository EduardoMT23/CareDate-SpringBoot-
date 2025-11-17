package inicio.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DatosMedPacDto {
    private Integer id;
    private Integer medicoId;
    private Integer pacienteId;
    private String diagnostico;
}