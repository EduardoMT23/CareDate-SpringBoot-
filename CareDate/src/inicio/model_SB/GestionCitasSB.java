package inicio.model_SB;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "gestionCitas")
public class GestionCitasSB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idGestionCitas")
    private Integer idGestionCitas;

    @Column(name = "diaCita")
    private java.sql.Date diaCita;

    @Column(name = "horarioCita")
    private java.sql.Time horarioCita;

    @Column(name = "motivoGeneral")
    private String motivoGeneral;

    @Column(name = "notasMed")
    private String notasMed;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPaciente")
    private PacienteSB paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idClinica")
    private ClinicaSB clinica;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idMedico")
    private MedicoSB medico;
}

