package inicio.repository;

import inicio.model_SB.ClinicaSB;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClinicaRepository extends JpaRepository<ClinicaSB, Integer> {
}