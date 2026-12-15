package sn.isep.dao;

import sn.isep.modele.Offre;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class OffreDAO {

    // EF-07 : Le vendeur publie une offre
    public void creer(Offre o) throws SQLException {
        String sql = "INSERT INTO offre (produit_id, boutique_id, prix, stock, etat, active) VALUES (?,?,?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, o.getProduitId());
            ps.setLong(2, o.getBoutiqueId());
            ps.setBigDecimal(3, o.getPrix());
            ps.setInt(4, o.getStock());
            ps.setString(5, o.getEtat());
            ps.setBoolean(6, o.isActive());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) o.setId(rs.getLong(1));
            }
        }
    }

    public Offre trouverParId(long id) throws SQLException {
        String sql = "SELECT * FROM offre WHERE id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    // Liste des offres d'une boutique
    public List<Offre> listerParBoutique(long boutiqueId) throws SQLException {
        List<Offre> list = new ArrayList<>();
        String sql = "SELECT * FROM offre WHERE boutique_id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, boutiqueId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    // EF-30 : Catalogue - seules les offres actives
    public List<Offre> listerActives() throws SQLException {
        List<Offre> list = new ArrayList<>();
        String sql = "SELECT * FROM offre WHERE active = true";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    // RG-03 : Mise a jour du stock
    public void mettreAJourStock(long id, int nouveauStock) throws SQLException {
        String sql = "UPDATE offre SET stock = ? WHERE id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, nouveauStock);
            ps.setLong(2, id);
            ps.executeUpdate();
        }
    }

    // EF-08 : Activation / desactivation d'une offre
    public void setActive(long id, boolean active) throws SQLException {
        String sql = "UPDATE offre SET active = ? WHERE id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setBoolean(1, active);
            ps.setLong(2, id);
            ps.executeUpdate();
        }
    }

    // RG-01 : Suspension d'une boutique -> desactive toutes ses offres
    public void desactiverParBoutique(long boutiqueId) throws SQLException {
        String sql = "UPDATE offre SET active = false WHERE boutique_id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, boutiqueId);
            ps.executeUpdate();
        }
    }

    private Offre map(ResultSet rs) throws SQLException {
        Offre o = new Offre();
        o.setId(rs.getLong("id"));
        o.setProduitId(rs.getLong("produit_id"));
        o.setBoutiqueId(rs.getLong("boutique_id"));
        o.setPrix(rs.getBigDecimal("prix"));
        o.setStock(rs.getInt("stock"));
        o.setEtat(rs.getString("etat"));
        o.setActive(rs.getBoolean("active"));
        return o;
    }
}
