package Lab5;

import java.io.File;

public class Demo {
    public static void main(String[] args){
File fl = new File("my_file.txt") ;
if(fl.exists()){
    System.out.println("File_exists and its name is :" + fl.getName()) ;
    System.out.println("File_exists and its absolute path is :" + fl.getAbsolutePath());
}
else{
    System.out.println("File dosn't exists") ;
}
    }
}     

