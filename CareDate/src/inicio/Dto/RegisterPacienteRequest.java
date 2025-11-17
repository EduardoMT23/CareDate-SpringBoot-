package inicio.Dto;

import lombok.Data;

@Data
public class RegisterPacienteRequest {
    private String nombre;
    private String aPaterno;
    private String aMaterno;
    private String usuario;
    private String curp;
    private String fechaNac;
    private String sexo;
    private String emailPaciente;
    private String password;

    public String getEmail() {
        return emailPaciente;
    }

    public String getaPaterno() {
        return aPaterno;
    }

    public String getaMaterno() {
        return aMaterno;
    }
}
