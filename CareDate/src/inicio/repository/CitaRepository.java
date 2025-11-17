package inicio.repository;

import inicio.model_SB.CitaSB;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CitaRepository extends JpaRepository<CitaSB, Integer> {
}