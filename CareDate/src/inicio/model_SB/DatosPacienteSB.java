package inicio.model_SB;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "datosPaciente")
public class DatosPacienteSB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDatosMedicos")
    private Integer idDatosMedicos;

    @Column(name = "alergias")
    private String alergias;

    @Column(name = "medicamentos")
    private String medicamentos;

    @Column(name = "cirugiasPrevias")
    private String cirugiasPrevias;

    @Column(name = "tipoSangre")
    private String tipoSangre;

    @Column(name = "enfermedadesCronicas")
    private String enfermedadesCronicas;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPaciente")
    private PacienteSB paciente;
}
