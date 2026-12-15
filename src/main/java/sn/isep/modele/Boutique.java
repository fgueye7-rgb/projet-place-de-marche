package sn.isep.modele;

public class Boutique {
    private Long id;
    private Long vendeurId;
    private String nom;
    private String description;
    private String statut; // EN_ATTENTE, VALIDEE, SUSPENDUE

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public Long getVendeurId(){return vendeurId;} public void setVendeurId(Long v){this.vendeurId=v;}
    public String getNom(){return nom;} public void setNom(String n){this.nom=n;}
    public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
    public String getStatut(){return statut;} public void setStatut(String s){this.statut=s;}
}