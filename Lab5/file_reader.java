package Lab5;

import java.io.FileReader;
import java.io.IOException;

public class file_reader {
    public static void main(String[] args) {
        try {
            FileReader reader = new FileReader("my_file.txt");
            int i;
            while ((i = reader.read()) != -1) {
                System.out.print((char) i);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }
}