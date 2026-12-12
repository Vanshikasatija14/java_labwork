package practicals;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StreamTokenizer;

public class FileHandlingDemo {
    public static void main(String[] args) {
        // Byte streams: write bytes to a file.
        String byteFileText = "Hello Java File Handling!";
        try (FileOutputStream output = new FileOutputStream("bytefile.txt")) {
            output.write(byteFileText.getBytes());
            System.out.println("Byte File Written Successfully!");
        } catch (IOException e) {
            System.out.println("Byte file write failed: " + e.getMessage());
        }

        // Byte streams: read bytes from the file.
        try (FileInputStream input = new FileInputStream("bytefile.txt")) {
            int value;
            System.out.println("\nReading Byte File:");
            while ((value = input.read()) != -1) {
                System.out.print((char) value);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Byte file read failed: " + e.getMessage());
        }

        // Character streams: write text.
        try (FileWriter writer = new FileWriter("student.txt")) {
            writer.write("Rahul 20\n");
            writer.write("Priya 21\n");
            writer.write("Aman 19\n");
            System.out.println("\nCharacter File Written!");
        } catch (IOException e) {
            System.out.println("Character file write failed: " + e.getMessage());
        }

        // Character streams: read text.
        try (FileReader reader = new FileReader("student.txt")) {
            int character;
            System.out.println("\nReading Student File:");
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Character file read failed: " + e.getMessage());
        }

        // StreamTokenizer: identify words and numbers.
        try (FileReader reader = new FileReader("student.txt")) {
            StreamTokenizer tokenizer = new StreamTokenizer(reader);
            System.out.println("\nReading Using StreamTokenizer:");
            while (tokenizer.nextToken() != StreamTokenizer.TT_EOF) {
                if (tokenizer.ttype == StreamTokenizer.TT_WORD) {
                    System.out.println("Word: " + tokenizer.sval);
                } else if (tokenizer.ttype == StreamTokenizer.TT_NUMBER) {
                    System.out.println("Number: " + tokenizer.nval);
                }
            }
        } catch (IOException e) {
            System.out.println("Tokenizer read failed: " + e.getMessage());
        }
    }
}
