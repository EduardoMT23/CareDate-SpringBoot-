package inicio.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DireccionDto {
    private Integer direccionId;
    private String calle;
    private String numero;
    private String colonia;
}