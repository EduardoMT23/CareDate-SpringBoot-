package inicio.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RelPacClinDto {
    private Integer id;
    private Integer pacienteId;
    private Integer clinicaId;
}
