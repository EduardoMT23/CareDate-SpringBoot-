package inicio.model_SB;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "paciente")
public class PacienteSB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "usuario")
    private String usuario;

    @Column(name = "password")
    private String password;

    @Column(name = "aPaterno")
    private String aPaterno;

    @Column(name = "aMaterno")
    private String aMaterno;

    @Column(name = "curp")
    private String curp;

    @Column(name = "fechaNac")
    private java.sql.Date fechaNac;

    @Column(name = "sexo")
    private String sexo;

    @Column(name = "emailPaciente")
    private String emailPaciente;


}

