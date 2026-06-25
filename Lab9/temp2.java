package Lab9;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class temp2 {
    public static void main(String[] args) {
    try {
        BufferedReader br = new BufferedReader(new FileReader("my_file.txt")) ; 
        BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt")) ; 
        String line ;
        while((line = br.readLine()) != null) {
            bw.write(line);
            bw.newLine();
        }
        bw.close();
    }
    catch(IOException e) {
        System.out.println("An error occurred while reading: " + e.getMessage());
    }

}
}
