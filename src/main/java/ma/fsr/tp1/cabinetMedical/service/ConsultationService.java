package ma.fsr.tp1.cabinetMedical.service;

import java.util.List;

import ma.fsr.tp1.cabinetMedical.model.Consultation;
import ma.fsr.tp1.cabinetMedical.repository.ConsultationRepository;
import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import ma.fsr.tp1.cabinetMedical.repository.RendezVousRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ConsultationService {
    private final ConsultationRepository consultations;
    private final RendezVousRepository rendezVous;

    public ConsultationService(ConsultationRepository consultations, RendezVousRepository rendezVous) {
        this.consultations = consultations;
        this.rendezVous = rendezVous;
    }

    public Consultation createConsultation(Consultation consultation) {
        Long appointmentId = consultation.getRendezVous().getId();
        if (appointmentId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "rendezVous.id est obligatoire");
        }

        RendezVous appointment = rendezVous.findById(appointmentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rendez-vous introuvable"));
        if (consultations.existsByRendezVousId(appointmentId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce rendez-vous a déjà une consultation");
        }

        consultation.setRendezVous(appointment);
        consultation.setId(null);
        return consultations.save(consultation);
    }

    public List<Consultation> listConsultations() {
        return consultations.findAll();
    }
}
