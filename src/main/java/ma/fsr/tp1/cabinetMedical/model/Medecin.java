package ma.fsr.tp1.cabinetMedical.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.*;
import lombok.Getter;
import lombok.Setter;
@Entity @Getter @Setter
public class Medecin {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank private String nom;
    @NotBlank private String specialite;
    @NotBlank @Email private String email;
}
