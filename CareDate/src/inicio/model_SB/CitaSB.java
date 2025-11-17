package inicio.model_SB;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "gestionCitas")
public class CitaSB
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idGestionCitas")
    private Integer idGestionCitas;

    @Column(name = "diaCita", nullable = false)
    private String diaCita;

    @Column(name = "horarioCita", nullable = false)
    private String horarioCita;

    @Column(name = "motivoGeneral", nullable = false)
    private String motivoGeneral;

    @Column(name = "notasMed", nullable = false)
    private String notasMed;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPaciente", nullable = false)
    private PacienteSB paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idClinica", nullable = false)
    private ClinicaSB clinica;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idMedico")
    private MedicoSB medico;
}

