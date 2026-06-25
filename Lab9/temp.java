package Lab9;
import java.util.* ;

public class temp {
    public static void main(String[] args ) {
        Scanner sc = new Scanner(System.in) ;
        System.out.println("enter your age : " ) ;
        int age = sc.nextInt() ;
        try {
            if(age <= 18){
                throw new Exception("You are not eligible ");
            }
        }
            catch(Exception e) {
                System.out.println("Exception occurred: " + e.getMessage());
            }
    }
}
