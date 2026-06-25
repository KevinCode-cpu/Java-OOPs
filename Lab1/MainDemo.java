package Lab1;

public class MainDemo {
    public static void main(String[] args) {
        Demo_d d = new Demo_d();
        d.a = 5 ;
        System.out.println("a : " +d.a);
        d.b = 8 ;
        d.showData(10);
        
        Demo_d e = new Demo_d();
        e.a = 20 ;
        e.b = 25 ;
        e.showData(50);

        System.out.println("a = " +d.a);
        System.out.println("b = " +d.b);
    }
    
   
}

class Demo_d {
    public int a ;
    public static int b; // In static, value once updated, can't be retrived previous value
    public void showData(int c){
        System.out.println("a : " +a);
        System.out.println("b : " +b);
        System.out.println("c : " +c);
    }

     static {
        Demo_d.b = 50;
        System.out.println("Static block called, b initialized to " + Demo_d.b);
    }
}

