package Lab5; 
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReadDemo {
    public static void main(String[] args) {
        try (FileReader fr = new FileReader("university_notes.txt");
             BufferedReader br = new BufferedReader(fr)) {
            
            String line;
            System.out.println("Reading content from the file:");
            
            // readLine() returns null when the end of the file is reached
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            
        } catch (IOException e) {
            System.out.println("An error occurred while reading: " + e.getMessage());
        }
    }
}