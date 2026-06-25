package Lab5;

import java.io.*;

public class ques1 {
    public static void main(String[] args) {

        try {

            File folder = new File("D:\\JavaFolder");
            folder.mkdir();

            File originalFile = new File("D:\\JavaFolder\\satyam.txt");
            FileWriter fw = new FileWriter(originalFile);

            fw.write("My name is satyam \n");
            fw.write("I am learning Java File Handling\n");
            fw.write("This is a sample program");
            fw.close();

            File copiedFile = new File("D:\\JavaFolder\\CopyFile.txt");

            FileReader fr = new FileReader(originalFile);
            FileWriter fw2 = new FileWriter(copiedFile);

            int ch;
            while((ch = fr.read()) != -1) {
                fw2.write(ch);
            }

            fr.close();
            fw2.close();

            System.out.println("Content of new file:");

            FileReader fr2 = new FileReader(copiedFile);
            int c;

            while((c = fr2.read()) != -1) {
                System.out.print((char)c);
            }

            fr2.close();

            if(originalFile.delete()) {
                System.out.println("\nOriginal file deleted successfully");
            }
            else {
                System.out.println("\nFile deletion failed");
            }

        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}