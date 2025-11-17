package inicio.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RelMedClinDto {
    private Integer id;
    private Integer medicoId;
    private Integer clinicaId;
}
