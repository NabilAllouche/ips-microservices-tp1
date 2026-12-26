package ma.fsr.tp1.cabinetMedical.web;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import ma.fsr.tp1.cabinetMedical.service.RendezVousService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rendez-vous")
public class RendezVousController {
    private final RendezVousService service;

    public RendezVousController(RendezVousService service) {
        this.service = service;
    }

    @Operation(tags = "Rendez-vous")
    @GetMapping
    public List<RendezVous> listRendezVous() {
        return service.listRendezVous();
    }

    @Operation(tags = "Rendez-vous")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RendezVous createRendezVous(@Valid @RequestBody RendezVous appointment) {
        return service.createRendezVous(appointment);
    }
}
