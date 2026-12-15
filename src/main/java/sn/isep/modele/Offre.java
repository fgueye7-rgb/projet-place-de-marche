package sn.isep.modele;
import java.math.BigDecimal;

public class Offre {
    private Long id;
    private Long produitId;
    private Long boutiqueId;
    private BigDecimal prix;
    private int stock;
    private String etat; // NEUF, OCCASION
    private boolean active = true;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getProduitId(){return produitId;} public void setProduitId(Long p){this.produitId=p;}
    public Long getBoutiqueId(){return boutiqueId;} public void setBoutiqueId(Long b){this.boutiqueId=b;}
    public BigDecimal getPrix(){return prix;} public void setPrix(BigDecimal p){this.prix=p;}
    public int getStock(){return stock;} public void setStock(int s){this.stock=s;}
    public String getEtat(){return etat;} public void setEtat(String e){this.etat=e;}
    public boolean isActive(){return active;} public void setActive(boolean a){this.active=a;}
}