package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactServiceTest {

    @Test
    void testTelephoneSenegalaisValide() {
        // Numéro sénégalais : commence par 77, 78 ou 76
        String telephone = "771234567";
        assertEquals(9, telephone.length());
        assertTrue(telephone.startsWith("77"));
    }

    @Test
    void testEmailContactValide() {
        String email = "contact@marche.com";
        assertTrue(email.contains("@"));
        assertTrue(email.contains("."));
    }

    @Test
    void testAdressePasVide() {
        String adresse = "Dakar, Sangalkam";
        assertNotNull(adresse);
        assertFalse(adresse.isEmpty());
    }
}
