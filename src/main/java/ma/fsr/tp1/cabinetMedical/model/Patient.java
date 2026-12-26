package ma.fsr.tp1.cabinetMedical.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
import lombok.Getter;
import lombok.Setter;
@Entity @Getter @Setter
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank private String nom;
    @NotNull private LocalDate dateNaissance;
    @NotBlank private String genre;
    @NotBlank private String telephone;
}
