package tn.esprit.tic.ssa.autoloc.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.tic.ssa.autoloc.domain.Client;
import tn.esprit.tic.ssa.autoloc.dto.ClientDTO;
import tn.esprit.tic.ssa.autoloc.exception.InvalidRequestException;
import tn.esprit.tic.ssa.autoloc.exception.ResourceNotFoundException;
import tn.esprit.tic.ssa.autoloc.mapper.ClientMapper;
import tn.esprit.tic.ssa.autoloc.repository.ClientRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tests unitaires de ClientService.
 *
 * Aucune base de donnees, aucun contexte Spring : le repository et le mapper
 * sont remplaces par des mocks Mockito, ce qui isole la logique metier du service.
 */
@ExtendWith(MockitoExtension.class)
@DisplayName("ClientService - tests unitaires")
class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private ClientMapper clientMapper;

    @InjectMocks
    private ClientService clientService;

    private Client entite(Long id) {
        Client c = new Client();
        c.setIdClient(id);
        c.setNom("Ben Salah");
        c.setPrenom("Amine");
        c.setEmail("amine@esprit.tn");
        c.setTelephone("20123456");
        c.setNumPermis("TN-12345");
        return c;
    }

    private ClientDTO dto(Long id, LocalDate dateInscription) {
        return new ClientDTO(id, "Ben Salah", "Amine", "amine@esprit.tn",
                "20123456", "TN-12345", dateInscription);
    }

    @Test
    @DisplayName("retrieveAll renvoie un DTO par entite trouvee")
    void retrieveAllMappeChaqueEntite() {
        Client c1 = entite(1L);
        Client c2 = entite(2L);
        ClientDTO d1 = dto(1L, LocalDate.now());
        ClientDTO d2 = dto(2L, LocalDate.now());
        when(clientRepository.findAll()).thenReturn(List.of(c1, c2));
        when(clientMapper.toDto(c1)).thenReturn(d1);
        when(clientMapper.toDto(c2)).thenReturn(d2);

        List<ClientDTO> resultat = clientService.retrieveAll();

        assertEquals(2, resultat.size());
        assertEquals(List.of(d1, d2), resultat);
        verify(clientRepository).findAll();
    }

    @Test
    @DisplayName("retrieve renvoie le DTO du client existant")
    void retrieveRenvoieLeDto() {
        Client c = entite(1L);
        ClientDTO attendu = dto(1L, LocalDate.now());
        when(clientRepository.findById(1L)).thenReturn(Optional.of(c));
        when(clientMapper.toDto(c)).thenReturn(attendu);

        assertSame(attendu, clientService.retrieve(1L));
    }

    @Test
    @DisplayName("retrieve leve ResourceNotFoundException si l'id n'existe pas")
    void retrieveInconnuLeveUneException() {
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> clientService.retrieve(99L));
    }

    @Test
    @DisplayName("add applique la date du jour quand dateInscription est absente")
    void addAppliqueLaDateDuJourParDefaut() {
        ClientDTO entree = dto(null, null);
        Client aEnregistrer = entite(null);
        aEnregistrer.setDateInscription(null);
        when(clientMapper.toEntity(entree)).thenReturn(aEnregistrer);
        when(clientRepository.save(any(Client.class))).thenAnswer(i -> i.getArgument(0));
        when(clientMapper.toDto(any(Client.class))).thenReturn(dto(1L, LocalDate.now()));

        clientService.add(entree);

        ArgumentCaptor<Client> capteur = ArgumentCaptor.forClass(Client.class);
        verify(clientRepository).save(capteur.capture());
        assertEquals(LocalDate.now(), capteur.getValue().getDateInscription());
    }

    @Test
    @DisplayName("add conserve la date d'inscription fournie")
    void addConserveLaDateFournie() {
        LocalDate dateFournie = LocalDate.of(2025, 3, 14);
        ClientDTO entree = dto(null, dateFournie);
        Client aEnregistrer = entite(null);
        aEnregistrer.setDateInscription(dateFournie);
        when(clientMapper.toEntity(entree)).thenReturn(aEnregistrer);
        when(clientRepository.save(any(Client.class))).thenAnswer(i -> i.getArgument(0));
        when(clientMapper.toDto(any(Client.class))).thenReturn(dto(1L, dateFournie));

        clientService.add(entree);

        ArgumentCaptor<Client> capteur = ArgumentCaptor.forClass(Client.class);
        verify(clientRepository).save(capteur.capture());
        assertEquals(dateFournie, capteur.getValue().getDateInscription());
    }

    @Test
    @DisplayName("update sans identifiant leve InvalidRequestException")
    void updateSansIdLeveUneException() {
        ClientDTO sansId = dto(null, LocalDate.now());

        assertThrows(InvalidRequestException.class, () -> clientService.update(sansId));
        verify(clientRepository, never()).save(any(Client.class));
    }

    @Test
    @DisplayName("update inconnu leve ResourceNotFoundException")
    void updateInconnuLeveUneException() {
        ClientDTO avecId = dto(42L, LocalDate.now());
        when(clientRepository.findById(42L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> clientService.update(avecId));
        verify(clientRepository, never()).save(any(Client.class));
    }

    @Test
    @DisplayName("remove supprime le client quand il existe")
    void removeSupprimeLeClientExistant() {
        when(clientRepository.existsById(1L)).thenReturn(true);

        clientService.remove(1L);

        verify(clientRepository).deleteById(1L);
    }

    @Test
    @DisplayName("remove inconnu leve ResourceNotFoundException et ne supprime rien")
    void removeInconnuNeSupprimeRien() {
        when(clientRepository.existsById(99L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> clientService.remove(99L));
        verify(clientRepository, never()).deleteById(any());
    }
}
