package ma.fsr.tp1.cabinetMedical.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
import lombok.Getter;
import lombok.Setter;
@Entity @Getter @Setter
public class RendezVous {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotNull private LocalDateTime dateRdv;
    @NotBlank private String statut;
    @NotNull @ManyToOne(optional = false) @JoinColumn(name="patient_id") private Patient patient;
    @NotNull @ManyToOne(optional = false) @JoinColumn(name="medecin_id") private Medecin medecin;
}
