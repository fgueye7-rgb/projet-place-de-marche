package sn.isep.modele;

public class Categorie {
    private Long id;
    private String nom;
    private Long parentId; // null = categorie principale

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNom(){return nom;} public void setNom(String n){this.nom=n;}
    public Long getParentId(){return parentId;} public void setParentId(Long p){this.parentId=p;}
}