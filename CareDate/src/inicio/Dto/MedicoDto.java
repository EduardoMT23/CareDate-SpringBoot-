package inicio.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MedicoDto {
    private Integer medicoId;
    private String nombre;
    private String apellido;
    private String especialidad;
    private String fechaNac;
    private String email;
    private String password;
    private String cedulaProfesional;
    private String telefono;


    public String getFechaNacimiento() {
        return fechaNac;
    }


    public void setFechaNacimiento(String fechaNac) {
        this.fechaNac = fechaNac;
    }
}
