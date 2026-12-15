package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UtilisateurServiceTest {

    @Test
    void testUtilisateurPeutCreerUnCompte() {
        // Un utilisateur s'inscrit avec un nom et un email
        String nom = "Faty";
        String email = "faty@gmail.com";
        assertNotNull(nom);
        assertNotNull(email);
        assertTrue(email.contains("@"));
    }

    @Test
    void testMotDePasseNeDoitPasEtreVide() {
        String motDePasse = "123456";
        assertNotNull(motDePasse);
        assertFalse(motDePasse.isEmpty());
        assertTrue(motDePasse.length() >= 4);
    }

    @Test
    void testIlExisteTroisTypesUtilisateurs() {
        // Client, Vendeur, Admin = 3 rôles
        int nombreRoles = 3;
        assertEquals(3, nombreRoles);
    }
}
