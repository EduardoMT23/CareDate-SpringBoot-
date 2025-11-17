package inicio.model_SB;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "medico")
public class MedicoSB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idMedico")
    private Integer idMedico;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "cedula_profesional")
    private String cedulaProfesional;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "ESPECIALIDAD")
    private String especialidad;

    @Column(name = "fechaNac")
    private String fechaNac;


    public String getFechaNacimiento() {
        return fechaNac;
    }

    public void setFechaNacimiento(String fechaNac) {
        this.fechaNac = fechaNac;
    }
}
