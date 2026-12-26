package ma.fsr.tp1.cabinetMedical.service;

import java.util.List;

import ma.fsr.tp1.cabinetMedical.model.Patient;
import ma.fsr.tp1.cabinetMedical.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PatientService {
    private final PatientRepository patients;

    public PatientService(PatientRepository patients) {
        this.patients = patients;
    }

    public Patient createPatient(Patient patient) {
        patient.setId(null);
        return patients.save(patient);
    }

    public List<Patient> listPatients() {
        return patients.findAll();
    }
}
