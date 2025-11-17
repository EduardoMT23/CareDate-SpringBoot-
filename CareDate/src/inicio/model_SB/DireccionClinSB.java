package inicio.model_SB;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "direccionClin")
public class DireccionClinSB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDireccionClin")
    private Integer idDireccionClin;

    @Column(name = "calleC")
    private String calleC;

    @Column(name = "numeroC")
    private String numeroC;

    @Column(name = "coloniaC")
    private String coloniaC;

    @Column(name = "cpC")
    private Integer cpC;

    @Column(name = "alcaldiaC")
    private String alcaldiaC;
}
