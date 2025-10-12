package ma.fstt.dao;

import jakarta.enterprise.context.ApplicationScoped;
import ma.fstt.dao.utils.DatabaseConnection;
import ma.fstt.entities.Commande;
import ma.fstt.service.ICommandeDao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class CommandeDaoImpl implements ICommandeDao {

    public CommandeDaoImpl() {
        // constructeur par défaut
    }

    @Override
    public void create(Commande commande) throws SQLException {
        String sql = "INSERT INTO commande (date_commande, id_client) VALUES (?, ?)";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preparedStatement.setDate(1, commande.getDateCommande());
            preparedStatement.setLong(2, commande.getIdClient());
            preparedStatement.executeUpdate();

            try (ResultSet generatedKeys = preparedStatement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    commande.setIdCommande(generatedKeys.getLong(1));
                }
            }
        }
    }

    @Override
    public void update(Commande commande) throws SQLException {
        String sql = "UPDATE commande SET date_commande = ?, id_client = ? WHERE id_commande = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setDate(1, commande.getDateCommande());
            preparedStatement.setLong(2, commande.getIdClient());
            preparedStatement.setLong(3, commande.getIdCommande());
            preparedStatement.executeUpdate();
        }
    }

    @Override
    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM commande WHERE id_commande = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();
        }
    }

    @Override
    public Commande findById(Long id) throws SQLException {
        String sql = "SELECT * FROM commande WHERE id_commande = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    return mapResultSetToCommande(resultSet);
                }
            }
        }
        return null;
    }

    @Override
    public List<Commande> findAll() throws SQLException {
        List<Commande> commandes = new ArrayList<>();
        String sql = "SELECT * FROM commande";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                commandes.add(mapResultSetToCommande(resultSet));
            }
        }
        return commandes;
    }

    @Override
    public List<Commande> findByClientId(Long idClient) throws SQLException {
        List<Commande> commandes = new ArrayList<>();
        String sql = "SELECT * FROM commande WHERE id_client = ?";
        try (Connection connection = DatabaseConnection.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setLong(1, idClient);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                while (resultSet.next()) {
                    commandes.add(mapResultSetToCommande(resultSet));
                }
            }
        }
        return commandes;
    }

    private Commande mapResultSetToCommande(ResultSet resultSet) throws SQLException {
        Commande commande = new Commande();
        commande.setIdCommande(resultSet.getLong("id_commande"));
        commande.setDateCommande(resultSet.getDate("date_commande"));
        commande.setIdClient(resultSet.getLong("id_client"));
        return commande;
    }
}
