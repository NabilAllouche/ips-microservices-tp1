package ma.fsr.tp1.cabinetMedical.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
import lombok.Getter;
import lombok.Setter;
@Entity @Getter @Setter
public class Consultation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotNull private LocalDate dateConsultation;
    @NotBlank private String rapport;
    @NotNull @OneToOne(optional = false) @JoinColumn(name="rendez_vous_id", unique=true) private RendezVous rendezVous;
}
