package ma.fsr.tp1.cabinetMedical;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CabinetIntegrationTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper objectMapper;
    @Test void patientCanBeCreatedAndListed() throws Exception {
        mvc.perform(post("/api/patients").contentType(MediaType.APPLICATION_JSON)
            .content("""
              {"nom":"Test Patient","dateNaissance":"1998-02-15","genre":"F","telephone":"0600000000"}
              """)).andExpect(status().isCreated()).andExpect(jsonPath("$.id").isNumber());
        mvc.perform(get("/api/patients")).andExpect(status().isOk())
            .andExpect(jsonPath("$[?(@.nom == 'Test Patient')]").exists());
    }
    @Test void missingPatientIsRejected() throws Exception {
        mvc.perform(post("/api/rendez-vous").contentType(MediaType.APPLICATION_JSON)
            .content("""
              {"dateRdv":"2027-01-05T10:00:00","statut":"PLANIFIE","patient":{"id":999999},"medecin":{"id":999999}}
              """)).andExpect(status().isNotFound());
    }
    @Test void invalidPatientIsRejected() throws Exception {
        mvc.perform(post("/api/patients").contentType(MediaType.APPLICATION_JSON).content("{}"))
            .andExpect(status().isBadRequest());
    }
    @Test void consultationCanBeCreatedOnlyOncePerAppointment() throws Exception {
        String patient = mvc.perform(post("/api/patients").contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"nom":"Patient Exemple","dateNaissance":"1998-02-15","genre":"F","telephone":"0600000000"}
                    """))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        String medecin = mvc.perform(post("/api/medecins").contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"nom":"Dr Exemple","specialite":"Generaliste","email":"doctor@example.com"}
                    """))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        long patientId = objectMapper.readTree(patient).get("id").asLong();
        long medecinId = objectMapper.readTree(medecin).get("id").asLong();
        String appointment = mvc.perform(post("/api/rendez-vous").contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"dateRdv":"2027-01-05T10:00:00","statut":"PLANIFIE","patient":{"id":%d},"medecin":{"id":%d}}
                    """.formatted(patientId, medecinId)))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        long appointmentId = objectMapper.readTree(appointment).get("id").asLong();
        String consultation = """
                {"dateConsultation":"2027-01-05","rapport":"Consultation initiale","rendezVous":{"id":%d}}
                """.formatted(appointmentId);

        mvc.perform(post("/api/consultations").contentType(MediaType.APPLICATION_JSON).content(consultation))
                .andExpect(status().isCreated());
        mvc.perform(post("/api/consultations").contentType(MediaType.APPLICATION_JSON).content(consultation))
                .andExpect(status().isConflict());
    }
    @Test void aDateCannotBeBookedTwiceEvenForAnotherDoctor() throws Exception {
        String patient = mvc.perform(post("/api/patients").contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"nom":"Patient Test","dateNaissance":"1998-02-15","genre":"F","telephone":"0600000000"}
                    """))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        String firstDoctor = mvc.perform(post("/api/medecins").contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"nom":"Premier médecin","specialite":"Generaliste","email":"first@example.com"}
                    """))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        String secondDoctor = mvc.perform(post("/api/medecins").contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"nom":"Deuxième médecin","specialite":"Generaliste","email":"second@example.com"}
                    """))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        long patientId = objectMapper.readTree(patient).get("id").asLong();
        long firstDoctorId = objectMapper.readTree(firstDoctor).get("id").asLong();
        long secondDoctorId = objectMapper.readTree(secondDoctor).get("id").asLong();
        String appointment = """
                {"dateRdv":"%s","statut":"PLANIFIE","patient":{"id":%d},"medecin":{"id":%d}}
                """;

        mvc.perform(post("/api/rendez-vous").contentType(MediaType.APPLICATION_JSON)
                .content(appointment.formatted("2027-04-10T09:00:00", patientId, firstDoctorId)))
                .andExpect(status().isCreated());
        mvc.perform(post("/api/rendez-vous").contentType(MediaType.APPLICATION_JSON)
                .content(appointment.formatted("2027-04-10T17:00:00", patientId, secondDoctorId)))
                .andExpect(status().isConflict());
        mvc.perform(post("/api/rendez-vous").contentType(MediaType.APPLICATION_JSON)
                .content(appointment.formatted("2027-04-11T00:00:00", patientId, secondDoctorId)))
                .andExpect(status().isCreated());
    }
}
