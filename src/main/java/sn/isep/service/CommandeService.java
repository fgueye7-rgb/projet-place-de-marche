package sn.isep.service;

import sn.isep.modele.Commande;
import sn.isep.modele.Offre;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

public class CommandeService {

    // RG-08 : Taux par defaut 10% si pas de taux vendeur / categorie
    public static final BigDecimal TAUX_DEFAUT = new BigDecimal("0.10");

    // RG-05 : Le prix est fige au moment de la commande = on utilise le prix de l'offre MAINTENANT
    // RG-09 : Total = somme (prix unitaire x quantite)
    public BigDecimal calculerTotal(List<Offre> offres, List<Integer> quantites) {
        BigDecimal total = BigDecimal.ZERO;
        for (int i = 0; i < offres.size(); i++) {
            BigDecimal prix = offres.get(i).getPrix();
            BigDecimal qte = new BigDecimal(quantites.get(i));
            total = total.add(prix.multiply(qte));
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    // RG-09 : Commission = prix x quantite x taux
    public BigDecimal calculerCommission(BigDecimal sousTotal, BigDecimal taux) {
        if (taux == null) taux = TAUX_DEFAUT;
        return sousTotal.multiply(taux).setScale(2, RoundingMode.HALF_UP);
    }

    // RG-09 : Net vendeur = sous-total - commission
    public BigDecimal calculerNetVendeur(BigDecimal sousTotal, BigDecimal commission) {
        return sousTotal.subtract(commission).setScale(2, RoundingMode.HALF_UP);
    }

    // EF-17 : Creation de la commande
    public Commande creerCommande(Long clientId, List<Offre> offres, List<Integer> quantites) {
        Commande c = new Commande();
        c.setClientId(clientId);
        c.setDateCommande(LocalDateTime.now());
        c.setStatut("EN_ATTENTE");
        c.setTotal(calculerTotal(offres, quantites));
        return c;
    }

    // RG-11 : On ne peut annuler que si pas encore PAYEE / EXPEDIEE
    public void annuler(Commande c) throws Exception {
        if ("PAYEE".equals(c.getStatut())) throw new Exception("Commande deja payee, remboursement a gerer");
        c.setStatut("ANNULEE");
    }
}
