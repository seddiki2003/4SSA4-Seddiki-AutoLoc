package tn.esprit.tic.ssa.autoloc.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Tests d'intégration : réponses DTO, contrôle de saisie et gestion globale des erreurs.
 */
@SpringBootTest
@AutoConfigureMockMvc
class ApiIntegrationTest {

    private static final String AGENCE_JSON = """
            {"nom":"AutoLoc Ariana","ville":"Ariana","adresse":"5 Rue de la Liberte","telephone":"71000111"}
            """;

    /** Extraction de l'id sans quantificateur enveloppant : evite le backtracking (sonar java:S8786). */
    private static final Pattern ID_AGENCE = Pattern.compile("\"idAgence\":(\\d+)");

    @Autowired
    private MockMvc mockMvc;

    @Test
    void clientEtVehiculeRetournentDesDto() throws Exception {
        String agence = mockMvc.perform(post("/agence").contentType(MediaType.APPLICATION_JSON).content(AGENCE_JSON))
                .andReturn().getResponse().getContentAsString();
        Matcher chercheurId = ID_AGENCE.matcher(agence);
        assertThat(chercheurId.find()).isTrue();
        String idAgence = chercheurId.group(1);

        mockMvc.perform(post("/vehicule/add-vehicule").contentType(MediaType.APPLICATION_JSON).content("""
                        {"immatriculation":"200 TU 1234","marque":"Peugeot","modele":"208","categorie":"CITADINE",
                         "tarifJournalier":90.5,"idAgence":%s}
                        """.formatted(idAgence)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idVehicule", notNullValue()))
                .andExpect(jsonPath("$.statut").value("DISPONIBLE"))
                .andExpect(jsonPath("$.nomAgence").value("AutoLoc Ariana"))
                .andExpect(jsonPath("$.agence").doesNotExist())
                .andExpect(jsonPath("$.reservations").doesNotExist());

        mockMvc.perform(post("/client/add-client").contentType(MediaType.APPLICATION_JSON).content("""
                        {"nom":"Ben Salah","prenom":"Amine","email":"amine.test@esprit.tn","telephone":"20123456","numPermis":"TN-12345"}
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.dateInscription", notNullValue()))
                .andExpect(jsonPath("$.reservations").doesNotExist());

        mockMvc.perform(get("/vehicule/retrieve-all-vehicules"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].immatriculation").value("200 TU 1234"));
    }

    @Test
    void saisieInvalideRetourne400AvecLeDetailParChamp() throws Exception {
        mockMvc.perform(post("/client/add-client").contentType(MediaType.APPLICATION_JSON).content("""
                        {"nom":"","prenom":"Amine","email":"pas-un-email","telephone":"12","numPermis":"TN-1"}
                        """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.erreurs.nom", notNullValue()))
                .andExpect(jsonPath("$.erreurs.email").value("Le format de l'email est invalide"))
                .andExpect(jsonPath("$.erreurs.telephone", notNullValue()))
                .andExpect(jsonPath("$.erreurs.numPermis", notNullValue()));
    }

    @Test
    void vehiculeAvecEquipementInexistantRetourne404() throws Exception {
        mockMvc.perform(post("/vehicule").contentType(MediaType.APPLICATION_JSON).content("""
                        {"immatriculation":"300 TU 1","marque":"Kia","modele":"Rio","categorie":"BERLINE",
                         "tarifJournalier":120,"idEquipements":[999]}
                        """))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message", containsString("introuvable")));
    }

    @Test
    void ressourceInexistanteRetourne404() throws Exception {
        mockMvc.perform(get("/vehicule/retrieve-vehicule/9999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message", containsString("introuvable")));
        mockMvc.perform(delete("/equipement/9999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void idNegatifEtJsonMalForme() throws Exception {
        mockMvc.perform(get("/client/-3"))
                .andExpect(status().isBadRequest());
        mockMvc.perform(post("/vehicule").contentType(MediaType.APPLICATION_JSON).content("{\"categorie\":\"AVION\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", containsString("JSON")));
    }

    @Test
    void miseAJourSansIdRetourne400() throws Exception {
        mockMvc.perform(put("/client/update-client").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"nom":"Ben","prenom":"Ali","email":"ali@esprit.tn","telephone":"20111222","numPermis":"TN-77777"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", containsString("obligatoire")));
    }

    @Test
    void emailDupliqueRetourne409() throws Exception {
        String body = """
                {"nom":"Trabelsi","prenom":"Sami","email":"doublon@esprit.tn","telephone":"22111222","numPermis":"TN-55555"}
                """;
        mockMvc.perform(post("/client").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isCreated());
        mockMvc.perform(post("/client").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isConflict());
    }
}
