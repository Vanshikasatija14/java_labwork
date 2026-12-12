package practicals;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnection {
    public static void main(String[] args) {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            System.out.println("JDBC Driver Loaded Successfully!");

            try (Connection connection = DbConfig.getConnection()) {
                System.out.println("Database Connected Successfully!");
                System.out.println("Connection Established!");
            }

            System.out.println("Connection Closed Successfully!");
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver not found. Check Maven dependency.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed. Check DbConfig.java and SQL Server.");
            e.printStackTrace();
        }
    }
}
