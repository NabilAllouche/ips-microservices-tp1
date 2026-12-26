package ma.fsr.tp1.cabinetMedical.web;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import ma.fsr.tp1.cabinetMedical.model.Consultation;
import ma.fsr.tp1.cabinetMedical.service.ConsultationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/consultations")
public class ConsultationController {
    private final ConsultationService service;

    public ConsultationController(ConsultationService service) {
        this.service = service;
    }

    @Operation(tags = "Consultations")
    @GetMapping
    public List<Consultation> listConsultations() {
        return service.listConsultations();
    }

    @Operation(tags = "Consultations")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Consultation createConsultation(@Valid @RequestBody Consultation consultation) {
        return service.createConsultation(consultation);
    }
}
