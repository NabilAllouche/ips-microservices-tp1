package ma.fsr.tp1.cabinetMedical.web;
import java.util.List;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import ma.fsr.tp1.cabinetMedical.model.*;
import ma.fsr.tp1.cabinetMedical.service.CabinetService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api")
public class CabinetController {
    private final CabinetService service;
    public CabinetController(CabinetService service) { this.service=service; }
    @Operation(tags = "Patients")
    @GetMapping("/patients") public List<Patient> patients() { return service.listPatients(); }
    @Operation(tags = "Patients")
    @PostMapping("/patients") @ResponseStatus(HttpStatus.CREATED) public Patient patient(@Valid @RequestBody Patient p) { return service.createPatient(p); }
    @Operation(tags = "Médecins")
    @GetMapping("/medecins") public List<Medecin> medecins() { return service.listMedecins(); }
    @Operation(tags = "Médecins")
    @PostMapping("/medecins") @ResponseStatus(HttpStatus.CREATED) public Medecin medecin(@Valid @RequestBody Medecin m) { return service.createMedecin(m); }
    @Operation(tags = "Rendez-vous")
    @GetMapping("/rendez-vous") public List<RendezVous> rendezVous() { return service.listRendezVous(); }
    @Operation(tags = "Rendez-vous")
    @PostMapping("/rendez-vous") @ResponseStatus(HttpStatus.CREATED) public RendezVous rendezVous(@Valid @RequestBody RendezVous r) { return service.createRendezVous(r); }
    @Operation(tags = "Consultations")
    @GetMapping("/consultations") public List<Consultation> consultations() { return service.listConsultations(); }
    @Operation(tags = "Consultations")
    @PostMapping("/consultations") @ResponseStatus(HttpStatus.CREATED) public Consultation consultation(@Valid @RequestBody Consultation c) { return service.createConsultation(c); }
}
