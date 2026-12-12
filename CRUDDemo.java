package practicals;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CRUDDemo {
    private static class Student {
        private final int id;
        private final String name;
        private final int age;

        Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        void display() {
            System.out.println(id + "  " + name + "  " + age);
        }
    }

    public static void main(String[] args) {
        try (Connection connection = DbConfig.getConnection()) {
            System.out.println("Database Connected!");

            // CREATE: insert the demo row only if it does not already exist.
            String insert = "IF NOT EXISTS (SELECT 1 FROM Student WHERE id = ?) "
                    + "INSERT INTO Student(id, name, age) VALUES (?, ?, ?)";
            try (PreparedStatement ps = connection.prepareStatement(insert)) {
                ps.setInt(1, 105);
                ps.setInt(2, 105);
                ps.setString(3, "Karan");
                ps.setInt(4, 21);
                ps.executeUpdate();
                System.out.println("Create operation checked/completed.");
            }

            // READ: map ResultSet rows to Java objects.
            List<Student> students = new ArrayList<>();
            String select = "SELECT id, name, age FROM Student ORDER BY id";
            try (PreparedStatement ps = connection.prepareStatement(select);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    int age = rs.getInt("age");
                    students.add(new Student(id, name, age));
                }
            }

            System.out.println("\nStudent Records:");
            for (Student student : students) {
                student.display();
            }

            // UPDATE.
            try (PreparedStatement ps = connection.prepareStatement(
                    "UPDATE Student SET age = ? WHERE id = ?")) {
                ps.setInt(1, 22);
                ps.setInt(2, 105);
                System.out.println("\nUpdated Records: " + ps.executeUpdate());
            }

            // DELETE: remove only the demo row created by this practical.
            try (PreparedStatement ps = connection.prepareStatement(
                    "DELETE FROM Student WHERE id = ?")) {
                ps.setInt(1, 105);
                System.out.println("Deleted Records: " + ps.executeUpdate());
            }

            System.out.println("\nCRUD Operations Completed!");
        } catch (SQLException e) {
            System.out.println("CRUD operation failed. Check database setup and DbConfig.java.");
            e.printStackTrace();
        }
    }
}
