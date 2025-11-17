package inicio.model_SB;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "relMedClin")
public class RelMedClinSB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRelMC")
    private Integer idRelMC;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idMedico")
    private MedicoSB medico;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idClinica")
    private ClinicaSB clinica;
}

