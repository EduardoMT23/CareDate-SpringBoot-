package inicio.repository;

import inicio.model_SB.PacienteSB;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<PacienteSB, Integer> {

    Optional<PacienteSB> findByEmailPaciente(String email);
    Optional<PacienteSB> findByEmailPacienteAndPassword(String email, String password);
    Optional<PacienteSB> findByCurp(String curp);
}