package ma.fsr.tp1.cabinetMedical.service;

import java.util.List;

import ma.fsr.tp1.cabinetMedical.model.Medecin;
import ma.fsr.tp1.cabinetMedical.repository.MedecinRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MedecinService {
    private final MedecinRepository medecins;

    public MedecinService(MedecinRepository medecins) {
        this.medecins = medecins;
    }

    public Medecin createMedecin(Medecin medecin) {
        medecin.setId(null);
        return medecins.save(medecin);
    }

    public List<Medecin> listMedecins() {
        return medecins.findAll();
    }
}
