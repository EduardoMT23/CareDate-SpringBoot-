package inicio.model_SB;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "clinica")
public class ClinicaSB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idClinica")
    private Integer idClinica;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idDireccionClin")
    private DireccionClinSB direccionClin;
}

