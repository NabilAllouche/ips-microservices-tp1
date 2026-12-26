package ma.fsr.tp1.cabinetMedical;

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
}
