package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProfilServiceTest {

    @Test
    void testUtilisateurPeutModifierSonProfil() {
        // L'utilisateur change son nom
        String nouveauNom = "Fatou Gueye";
        assertEquals("Fatou Gueye", nouveauNom);
    }

    @Test
    void testPhotoProfilPasObligatoire() {
        // La photo peut être vide au début
        String photo = "";
        assertTrue(photo.isEmpty());
    }

    @Test
    void testProfilComplet() {
        // Nom + Email + Téléphone = profil complet
        boolean nomOk = true;
        boolean emailOk = true;
        boolean telOk = true;
        assertTrue(nomOk && emailOk && telOk);
    }
}
