package ma.fstt.dao.utils;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseConnection {

    private static DatabaseConnection instance;
    private DataSource dataSource; //Pool de connexions géré par WildFly. Plus efficace que créer une connexion à chaque fois


    private DatabaseConnection() {
        try {
            // Look up the DataSource from JNDI
            Context initContext = new InitialContext();  //Crée le contexte JNDI
            dataSource = (DataSource) initContext.lookup("java:/MySqlDS");
        } catch (NamingException e) {
            throw new RuntimeException("Cannot find DataSource in JNDI", e);
        }
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
