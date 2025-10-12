package ma.fstt.dao;

import jakarta.enterprise.context.ApplicationScoped;
import ma.fstt.dao.utils.DatabaseConnection;
import ma.fstt.entities.LigneCommande;
import ma.fstt.service.ILigneCommandeDao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class LigneCommandeDaoImpl implements ILigneCommandeDao {

    public LigneCommandeDaoImpl() {
        // constructeur par défaut
    }

    @Override
    public void create(LigneCommande ligneCommande) throws SQLException {
        String sql = "INSERT INTO ligne_commande (id_commande, id_produit, quantite, prix_total) VALUES (?, ?, ?, ?)";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setLong(1, ligneCommande.getIdCommande());
            preparedStatement.setLong(2, ligneCommande.getIdProduit());
            preparedStatement.setInt(3, ligneCommande.getQuantite());
            preparedStatement.setDouble(4, ligneCommande.getPrixTotal());
            preparedStatement.executeUpdate();

            try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    ligneCommande.setIdLigne(generatedKeys.getLong(1));
                }
            }
        }
    }

    @Override
    public void update(LigneCommande ligneCommande) throws SQLException {
        String sql = "UPDATE ligne_commande SET id_commande = ?, id_produit = ?, quantite = ?, prix_total = ? WHERE id_ligne = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, ligneCommande.getIdCommande());
            preparedStatement.setLong(2, ligneCommande.getIdProduit());
            preparedStatement.setInt(3, ligneCommande.getQuantite());
            preparedStatement.setDouble(4, ligneCommande.getPrixTotal());
            preparedStatement.setLong(5, ligneCommande.getIdLigne());
            preparedStatement.executeUpdate();
        }
    }

    @Override
    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM ligne_commande WHERE id_ligne = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();
        }
    }

    @Override
    public LigneCommande findById(Long id) throws SQLException {
        String sql = "SELECT * FROM ligne_commande WHERE id_ligne = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultSetToLigneCommande(resultSet);
                }
            }
        }
        return null;
    }

    @Override
    public List<LigneCommande> findAll() throws SQLException {
        List<LigneCommande> lignes = new ArrayList<>();
        String sql = "SELECT * FROM ligne_commande";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                lignes.add(mapResultSetToLigneCommande(resultSet));
            }
        }
        return lignes;
    }

    @Override
    public List<LigneCommande> findByCommandeId(Long idCommande) throws SQLException {
        List<LigneCommande> lignes = new ArrayList<>();
        String sql = "SELECT * FROM ligne_commande WHERE id_commande = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, idCommande);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    lignes.add(mapResultSetToLigneCommande(resultSet));
                }
            }
        }
        return lignes;
    }

    private LigneCommande mapResultSetToLigneCommande(ResultSet resultSet) throws SQLException {
        LigneCommande ligne = new LigneCommande();
        ligne.setIdLigne(resultSet.getLong("id_ligne"));
        ligne.setIdCommande(resultSet.getLong("id_commande"));
        ligne.setIdProduit(resultSet.getLong("id_produit"));
        ligne.setQuantite(resultSet.getInt("quantite"));
        ligne.setPrixTotal(resultSet.getDouble("prix_total"));
        return ligne;
    }
}
