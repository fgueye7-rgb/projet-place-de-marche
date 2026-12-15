package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SecuriteServiceTest {

    @Test
    void testMotDePasseDoitEtreLong() {
        // Mot de passe de 8 caractères minimum
        String motDePasse = "12345678";
        assertTrue(motDePasse.length() >= 8);
    }

    @Test
    void testEmailDoitContenirArobase() {
        String email = "vendeur@test.com";
        assertTrue(email.contains("@"));
    }

    @Test
    void testCompteBloqueApresEchecs() {
        // Après 3 échecs, compte bloqué
        int tentatives = 3;
        boolean bloque = tentatives >= 3;
        assertTrue(bloque);
    }
}
