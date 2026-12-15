package sn.isep.service;

import sn.isep.modele.Offre;

public class StockService {

    // RG-03 : Le stock ne peut jamais etre negatif
    public int stockDisponible(Offre o) {
        if (o == null) return 0;
        return Math.max(0, o.getStock());
    }

    // RG-04 : La quantite dans le panier ne peut pas depasser le stock dispo
    public void verifierQuantitePanier(Offre o, int quantite) throws Exception {
        if (quantite <= 0) throw new Exception("Quantite invalide");
        if (quantite > stockDisponible(o)) {
            throw new Exception("Stock insuffisant : il ne reste que " + stockDisponible(o) + " en stock");
        }
    }

    // RG-03 + EF-14 : Reservation a la creation de la commande
    public void reserver(Offre o, int quantite) throws Exception {
        verifierQuantitePanier(o, quantite);
        o.setStock(o.getStock() - quantite);
    }

    // RG-06 : Liberation si commande expiree ou annulee
    public void liberer(Offre o, int quantite) {
        if (o != null && quantite > 0) {
            o.setStock(o.getStock() + quantite);
        }
    }
}
