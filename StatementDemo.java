package practicals;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementDemo {
    public static void main(String[] args) {
        String insertSql =
                "IF NOT EXISTS (SELECT 1 FROM Student WHERE id = ?) "
              + "INSERT INTO Student(id, name, age) VALUES (?, ?, ?)";

        String updateSql = "UPDATE Student SET age = ? WHERE id = ?";
        String selectSql = "SELECT id, name, age FROM Student ORDER BY id";

        try (Connection connection = DbConfig.getConnection()) {
            System.out.println("Database Connected!");

            // PreparedStatement: parameterized INSERT; safe to run repeatedly.
            try (PreparedStatement ps = connection.prepareStatement(insertSql)) {
                ps.setInt(1, 104);
                ps.setInt(2, 104);
                ps.setString(3, "Neha");
                ps.setInt(4, 20);
                ps.executeUpdate();
                System.out.println("Insert checked/completed for ID 104.");
            }

            // PreparedStatement: UPDATE.
            try (PreparedStatement ps = connection.prepareStatement(updateSql)) {
                ps.setInt(1, 22);
                ps.setInt(2, 104);
                int rows = ps.executeUpdate();
                System.out.println(rows + " record(s) updated.");
            }

            // Statement + executeQuery: SELECT.
            try (Statement statement = connection.createStatement();
                 ResultSet rs = statement.executeQuery(selectSql)) {
                System.out.println("\nStudent Records:");
                while (rs.next()) {
                    System.out.println(
                            rs.getInt("id") + " "
                            + rs.getString("name") + " "
                            + rs.getInt("age"));
                }
            }
        } catch (SQLException e) {
            System.out.println("SQL operation failed. Check database setup and DbConfig.java.");
            e.printStackTrace();
        }
    }
}
