package practicals;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileCollectionIntegration {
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
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "Rahul", 20));
        students.add(new Student(102, "Priya", 21));
        students.add(new Student(103, "Aman", 19));

        System.out.println("Students Added Successfully!");

        // Export collection to CSV.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("students.csv"))) {
            writer.write("ID,Name,Age");
            writer.newLine();

            for (Student student : students) {
                writer.write(student.id + "," + student.name + "," + student.age);
                writer.newLine();
            }
            System.out.println("CSV File Created Successfully!");
        } catch (IOException e) {
            System.out.println("File Writing Error: " + e.getMessage());
            return;
        }

        // Import CSV records into a new collection and validate fields.
        ArrayList<Student> importedStudents = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("students.csv"))) {
            reader.readLine(); // Skip CSV header.
            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",", -1);

                if (data.length != 3) {
                    System.out.println("Invalid Record: " + line);
                    continue;
                }

                try {
                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    int age = Integer.parseInt(data[2].trim());

                    if (id <= 0 || name.isEmpty() || age < 1 || age > 100) {
                        System.out.println("Invalid Data: " + line);
                        continue;
                    }

                    importedStudents.add(new Student(id, name, age));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid Number: " + line);
                }
            }

            System.out.println("CSV Data Imported Successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("CSV File Not Found!");
            return;
        } catch (IOException e) {
            System.out.println("File Reading Error: " + e.getMessage());
            return;
        }

        System.out.println("\nImported Student Records:");
        System.out.println("ID  Name  Age");
        for (Student student : importedStudents) {
            student.display();
        }

        System.out.println("\nTotal Students: " + importedStudents.size());
        System.out.println("Program Completed!");
    }
}
