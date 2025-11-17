package inicio.Dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {
    private String tipoUsuario;
    private Integer id;
    private String nombre;
    private String aPaterno;
    private String aMaterno;
    private String email;
    private String token;
}