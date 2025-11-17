package inicio.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PacienteDto {
    private Integer pacienteId;
    private String nombre;
    private String usuario;
    private String apellido;
    private String telefono;
    private String correo;
    private String emailPaciente;
    private String password;
    private String aPaterno;
    private String aMaterno;
    private String curp;
    private String fechaNac;
    private String sexo;
}

