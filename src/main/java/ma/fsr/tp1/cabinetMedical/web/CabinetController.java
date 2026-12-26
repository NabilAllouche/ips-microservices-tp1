package ma.fsr.tp1.cabinetMedical.web;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import ma.fsr.tp1.cabinetMedical.model.Consultation;
import ma.fsr.tp1.cabinetMedical.model.Medecin;
import ma.fsr.tp1.cabinetMedical.model.Patient;
import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import ma.fsr.tp1.cabinetMedical.service.CabinetService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CabinetController {
    private final CabinetService service;

    public CabinetController(CabinetService service) {
        this.service = service;
    }

    @Operation(tags = "Patients")
    @GetMapping("/patients")
    public List<Patient> listPatients() {
        return service.listPatients();
    }

    @Operation(tags = "Patients")
    @PostMapping("/patients")
    @ResponseStatus(HttpStatus.CREATED)
    public Patient createPatient(@Valid @RequestBody Patient patient) {
        return service.createPatient(patient);
    }

    @Operation(tags = "Médecins")
    @GetMapping("/medecins")
    public List<Medecin> listMedecins() {
        return service.listMedecins();
    }

    @Operation(tags = "Médecins")
    @PostMapping("/medecins")
    @ResponseStatus(HttpStatus.CREATED)
    public Medecin createMedecin(@Valid @RequestBody Medecin medecin) {
        return service.createMedecin(medecin);
    }

    @Operation(tags = "Rendez-vous")
    @GetMapping("/rendez-vous")
    public List<RendezVous> listRendezVous() {
        return service.listRendezVous();
    }

    @Operation(tags = "Rendez-vous")
    @PostMapping("/rendez-vous")
    @ResponseStatus(HttpStatus.CREATED)
    public RendezVous createRendezVous(@Valid @RequestBody RendezVous appointment) {
        return service.createRendezVous(appointment);
    }

    @Operation(tags = "Consultations")
    @GetMapping("/consultations")
    public List<Consultation> listConsultations() {
        return service.listConsultations();
    }

    @Operation(tags = "Consultations")
    @PostMapping("/consultations")
    @ResponseStatus(HttpStatus.CREATED)
    public Consultation createConsultation(@Valid @RequestBody Consultation consultation) {
        return service.createConsultation(consultation);
    }
}
