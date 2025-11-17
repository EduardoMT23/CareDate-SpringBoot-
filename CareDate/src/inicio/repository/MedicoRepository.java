package inicio.repository;

import inicio.model_SB.MedicoSB;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MedicoRepository extends JpaRepository<MedicoSB, Integer> {

    Optional<MedicoSB> findByEmail(String email);
    MedicoSB findByEmailAndPassword(String email, String password);

}

