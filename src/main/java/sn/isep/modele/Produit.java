package sn.isep.modele;

public class Produit {
    private Long id;
    private String nom;
    private String description;
    private String marque;
    private Long categorieId;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNom(){return nom;} public void setNom(String n){this.nom=n;}
    public String getDescription(){return description;} public void setDescription(String d){this.description=d;}
    public String getMarque(){return marque;} public void setMarque(String m){this.marque=m;}
    public Long getCategorieId(){return categorieId;} public void setCategorieId(Long c){this.categorieId=c;}
}