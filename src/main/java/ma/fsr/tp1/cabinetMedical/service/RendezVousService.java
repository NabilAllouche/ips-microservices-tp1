package ma.fsr.tp1.cabinetMedical.service;

import java.time.LocalDateTime;
import java.util.List;

import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import ma.fsr.tp1.cabinetMedical.repository.RendezVousRepository;
import ma.fsr.tp1.cabinetMedical.model.Patient;
import ma.fsr.tp1.cabinetMedical.model.Medecin;
import ma.fsr.tp1.cabinetMedical.repository.PatientRepository;
import ma.fsr.tp1.cabinetMedical.repository.MedecinRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RendezVousService {
    private final RendezVousRepository rendezVous;
    private final PatientRepository patients;
    private final MedecinRepository medecins;

    public RendezVousService(RendezVousRepository rendezVous, PatientRepository patients,
                             MedecinRepository medecins) {
        this.rendezVous = rendezVous;
        this.patients = patients;
        this.medecins = medecins;
    }

    public RendezVous createRendezVous(RendezVous appointment) {
        Long patientId = appointment.getPatient().getId();
        Long medecinId = appointment.getMedecin().getId();
        if (patientId == null || medecinId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "patient.id et medecin.id sont obligatoires");
        }

        Patient patient = patients.findById(patientId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient introuvable"));
        Medecin medecin = medecins.findById(medecinId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Médecin introuvable"));

        LocalDateTime startOfDay = appointment.getDateRdv().toLocalDate().atStartOfDay();
        LocalDateTime startOfNextDay = startOfDay.plusDays(1);
        if (rendezVous.existsByDateRdvGreaterThanEqualAndDateRdvLessThan(startOfDay, startOfNextDay)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Un rendez-vous existe déjà à cette date");
        }

        appointment.setPatient(patient);
        appointment.setMedecin(medecin);
        appointment.setId(null);
        return rendezVous.save(appointment);
    }

    public List<RendezVous> listRendezVous() {
        return rendezVous.findAll();
    }
}
