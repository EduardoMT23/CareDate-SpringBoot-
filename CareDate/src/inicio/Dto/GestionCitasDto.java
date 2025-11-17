package inicio.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class GestionCitasDto {
    private Integer idGestion;
    private Integer citaId;
    private String estatus;
    private String observaciones;
}

