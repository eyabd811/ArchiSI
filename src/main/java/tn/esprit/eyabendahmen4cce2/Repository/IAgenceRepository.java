package tn.esprit.eyabendahmen4cce2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.eyabendahmen4cce2.Domain.Agence;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
}
