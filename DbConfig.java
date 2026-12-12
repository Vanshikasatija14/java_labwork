package practicals;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Shared SQL Server connection settings for Lectures 34-42.
 * Edit only PASSWORD if you use SQL Server Authentication with the "sa" login.
 */
public final class DbConfig {
    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=CollegeDB;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    private static final String USERNAME = "sa";

    
    private static final String PASSWORD = "mypass";

    private DbConfig() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
