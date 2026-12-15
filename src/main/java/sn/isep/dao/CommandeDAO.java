package sn.isep.dao;

import sn.isep.modele.Commande;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommandeDAO {

    public void creer(Commande cmd) throws SQLException {
        String sql = "INSERT INTO commande (client_id, date_commande, statut, total) VALUES (?,?,?,?)";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, cmd.getClientId());
            ps.setTimestamp(2, Timestamp.valueOf(cmd.getDateCommande()));
            ps.setString(3, cmd.getStatut());
            ps.setBigDecimal(4, cmd.getTotal());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) cmd.setId(rs.getLong(1));
            }
        }
    }

    public Commande trouverParId(long id) throws SQLException {
        String sql = "SELECT * FROM commande WHERE id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        }
        return null;
    }

    public List<Commande> listerParClient(long clientId) throws SQLException {
        List<Commande> list = new ArrayList<>();
        String sql = "SELECT * FROM commande WHERE client_id = ? ORDER BY id DESC";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, clientId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public List<Commande> listerToutes() throws SQLException {
        List<Commande> list = new ArrayList<>();
        String sql = "SELECT * FROM commande ORDER BY id DESC";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public void changerStatut(long id, String statut) throws SQLException {
        String sql = "UPDATE commande SET statut = ? WHERE id = ?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, statut);
            ps.setLong(2, id);
            ps.executeUpdate();
        }
    }

    private Commande map(ResultSet rs) throws SQLException {
        Commande cmd = new Commande();
        cmd.setId(rs.getLong("id"));
        cmd.setClientId(rs.getLong("client_id"));
        Timestamp ts = rs.getTimestamp("date_commande");
        if (ts != null) cmd.setDateCommande(ts.toLocalDateTime());
        cmd.setStatut(rs.getString("statut"));
        cmd.setTotal(rs.getBigDecimal("total"));
        return cmd;
    }
}