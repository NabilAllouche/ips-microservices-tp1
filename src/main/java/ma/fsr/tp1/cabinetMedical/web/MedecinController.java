package ma.fsr.tp1.cabinetMedical.web;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import ma.fsr.tp1.cabinetMedical.model.Medecin;
import ma.fsr.tp1.cabinetMedical.service.MedecinService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/medecins")
public class MedecinController {
    private final MedecinService service;

    public MedecinController(MedecinService service) {
        this.service = service;
    }

    @Operation(tags = "Médecins")
    @GetMapping
    public List<Medecin> listMedecins() {
        return service.listMedecins();
    }

    @Operation(tags = "Médecins")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Medecin createMedecin(@Valid @RequestBody Medecin medecin) {
        return service.createMedecin(medecin);
    }
}
