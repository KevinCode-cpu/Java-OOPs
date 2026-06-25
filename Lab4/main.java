import java.util.Scanner ;

class circle {
  private double radius ;
  private String color ;

circle() {
radius = 1.0 ;
color = "red" ;
}

circle(double rad){
radius = rad ; 
}

public double getRadius() {
return radius ; 
}

public double getArea() {
return 3.14*radius*radius ;
}

}

public class main {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in) ;
double Radius = sc.nextDouble() ;

circle c = new circle(Radius) ;
System.out.println("Radius of circle is : " + c.getRadius()) ;

System.out.println("Area of the circle is : " + c.getArea()) ;
}
}