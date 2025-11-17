package inicio.model_SB;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "relDirPac")
public class RelDirPacSB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRelDirPac")
    private Integer idRelDirPac;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idDireccion")
    private DireccionSB direccion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idPaciente")
    private PacienteSB paciente;
}

