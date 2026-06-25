package Lab5;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriteDemo {
    public static void main(String[] args) {
        // We use try-with-resources to automatically close the stream
        try (FileWriter fw = new FileWriter("university_notes.txt");
             BufferedWriter bw = new BufferedWriter(fw)) {
            
            bw.write("Module II: Exception and File Handling");
            bw.newLine(); // Adds a platform-independent new line
            bw.write("Learning BufferedReader and BufferedWriter.");
            bw.newLine();
            bw.write("Buffering makes I/O efficient.");
            
            System.out.println("Data successfully written to file.");
            
        } catch (IOException e) {
            System.out.println("An error occurred while writing: " + e.getMessage());
        }
    }
}