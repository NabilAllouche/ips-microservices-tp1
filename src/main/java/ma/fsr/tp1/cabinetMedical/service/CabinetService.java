package ma.fsr.tp1.cabinetMedical.service;

import java.util.List;

import ma.fsr.tp1.cabinetMedical.model.Consultation;
import ma.fsr.tp1.cabinetMedical.model.Medecin;
import ma.fsr.tp1.cabinetMedical.model.Patient;
import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import ma.fsr.tp1.cabinetMedical.repository.ConsultationRepository;
import ma.fsr.tp1.cabinetMedical.repository.MedecinRepository;
import ma.fsr.tp1.cabinetMedical.repository.PatientRepository;
import ma.fsr.tp1.cabinetMedical.repository.RendezVousRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class CabinetService {
    private final PatientRepository patients;
    private final MedecinRepository medecins;
    private final RendezVousRepository rendezVous;
    private final ConsultationRepository consultations;

    public CabinetService(PatientRepository patients, MedecinRepository medecins,
                          RendezVousRepository rendezVous, ConsultationRepository consultations) {
        this.patients = patients;
        this.medecins = medecins;
        this.rendezVous = rendezVous;
        this.consultations = consultations;
    }

    public Patient createPatient(Patient patient) {
        patient.setId(null);
        return patients.save(patient);
    }

    public List<Patient> listPatients() {
        return patients.findAll();
    }

    public Medecin createMedecin(Medecin medecin) {
        medecin.setId(null);
        return medecins.save(medecin);
    }

    public List<Medecin> listMedecins() {
        return medecins.findAll();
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

        appointment.setPatient(patient);
        appointment.setMedecin(medecin);
        appointment.setId(null);
        return rendezVous.save(appointment);
    }

    public List<RendezVous> listRendezVous() {
        return rendezVous.findAll();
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
