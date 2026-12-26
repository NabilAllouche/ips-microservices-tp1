package ma.fsr.tp1.cabinetMedical.repository;

import java.time.LocalDateTime;

import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {
    boolean existsByDateRdvGreaterThanEqualAndDateRdvLessThan(LocalDateTime start, LocalDateTime end);
}
