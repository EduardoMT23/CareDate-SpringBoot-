package inicio.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ClinicaDto {
    private Integer clinicaId;
    private String nombre;
    private String direccion;
    private String telefono;
    private Integer direccionId;
}