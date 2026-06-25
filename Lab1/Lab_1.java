package Lab1;
 class temp{
    public int b;

    public void show(int a) {
        a = 5;
        System.out.println("a = " + a);
        System.out.println("b = " + b); }
    public static void display(){  // static in method means no need to create object for the class 
         System.out.println("Hello bhai") ;
        }
}
 public class Lab_1 {
    public static void main(String[] args){
	    System.out.println("kya hal chal....!");
        // temp d = new temp();
        // d.b = 10;
        // d.show(12);
        temp.display() ; // static method called without creating object of the class
    }
 }
    
