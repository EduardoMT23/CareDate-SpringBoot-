package inicio.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RelDirPacDto {
    private Integer id;
    private Integer direccionId;
    private Integer pacienteId;
}
