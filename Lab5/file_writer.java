package Lab5;

import java.io.FileWriter;
import java.io.IOException;

public class file_writer {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("my_file.txt");
            writer.write("Hello Advanced Programming!");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }
}

