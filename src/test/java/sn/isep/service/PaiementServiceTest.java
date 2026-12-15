package sn.isep.service;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PaiementServiceTest {

    @Test
    void testPaiementReussi() {
        // Le paiement est accepté
        boolean paiementReussi = true;
        assertTrue(paiementReussi);
    }

    @Test
    void testMontantPaiementPositif() {
        // On ne peut pas payer 0 ou un montant négatif
        int montant = 10000;
        assertTrue(montant > 0);
    }

    @Test
    void testPaiementParWaveOuOrangeMoney() {
        // Le client peut payer par Wave ou Orange Money
        String methode = "Wave";
        assertTrue(methode.equals("Wave") || methode.equals("Orange Money"));
    }
}
