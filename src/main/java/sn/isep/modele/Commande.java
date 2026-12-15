package sn.isep.modele;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Commande {
    private Long id;
    private Long clientId;
    private LocalDateTime dateCommande;
    private String statut; // EN_ATTENTE, PAYEE, ANNULEE
    private BigDecimal total;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getClientId(){return clientId;} public void setClientId(Long c){this.clientId=c;}
    public LocalDateTime getDateCommande(){return dateCommande;} public void setDateCommande(LocalDateTime d){this.dateCommande=d;}
    public String getStatut(){return statut;} public void setStatut(String s){this.statut=s;}
    public BigDecimal getTotal(){return total;} public void setTotal(BigDecimal t){this.total=t;}
}