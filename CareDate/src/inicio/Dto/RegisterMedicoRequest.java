package inicio.Dto;

import lombok.Data;

@Data
public class RegisterMedicoRequest {
    private String nombre;
    private String apellido;
    private String especialidad;
    private String fechaNac;
    private String email;
    private String password;
    private String cedulaProfesional;
    private String telefono;

    public String getCedula() {
        return cedulaProfesional;
    }

}