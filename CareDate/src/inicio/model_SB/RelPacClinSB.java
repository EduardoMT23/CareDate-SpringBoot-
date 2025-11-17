package inicio.model_SB;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "relPacClin")
public class RelPacClinSB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRelPC")
    private Integer idRelPC;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPaciente")
    private PacienteSB paciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idClinica")
    private ClinicaSB clinica;
}

