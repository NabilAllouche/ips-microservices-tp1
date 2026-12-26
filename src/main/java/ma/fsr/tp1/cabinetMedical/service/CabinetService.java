package ma.fsr.tp1.cabinetMedical.service;
import java.util.List;
import ma.fsr.tp1.cabinetMedical.model.*;
import ma.fsr.tp1.cabinetMedical.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
@Service @Transactional
public class CabinetService {
    private final PatientRepository patients; private final MedecinRepository medecins;
    private final RendezVousRepository rendezVous; private final ConsultationRepository consultations;
    public CabinetService(PatientRepository p, MedecinRepository m, RendezVousRepository r, ConsultationRepository c) { patients=p; medecins=m; rendezVous=r; consultations=c; }
    public Patient createPatient(Patient p) { p.setId(null); return patients.save(p); }
    public List<Patient> listPatients() { return patients.findAll(); }
    public Medecin createMedecin(Medecin m) { m.setId(null); return medecins.save(m); }
    public List<Medecin> listMedecins() { return medecins.findAll(); }
    public RendezVous createRendezVous(RendezVous r) {
        Long patientId = r.getPatient().getId(), medecinId = r.getMedecin().getId();
        if (patientId == null || medecinId == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "patient.id et medecin.id sont obligatoires");
        r.setPatient(patients.findById(patientId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient introuvable")));
        r.setMedecin(medecins.findById(medecinId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Médecin introuvable")));
        r.setId(null); return rendezVous.save(r);
    }
    public List<RendezVous> listRendezVous() { return rendezVous.findAll(); }
    public Consultation createConsultation(Consultation c) {
        Long id=c.getRendezVous().getId();
        if (id == null) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "rendezVous.id est obligatoire");
        RendezVous r=rendezVous.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Rendez-vous introuvable"));
        if (consultations.findAll().stream().anyMatch(x -> x.getRendezVous().getId().equals(id))) throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce rendez-vous a déjà une consultation");
        c.setRendezVous(r); c.setId(null); return consultations.save(c);
    }
    public List<Consultation> listConsultations() { return consultations.findAll(); }
}
