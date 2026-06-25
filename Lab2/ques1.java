// write a programm to calculate area and volume using single inheritance and multilevel inheritance where the input can be taken by user 

package Lab2;
import java.util.Scanner;


class Area {
    public double getArea(double length, double width) {
        return length * width;
    }
}


class Volume extends Area {
    public double getVolume(double area, double height) {
        return area * height;
    }
}

public class ques1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter length of object in m: ") ;
        double length = sc.nextDouble() ;
        System.out.println("enter width of object in m: ") ;
        double width = sc.nextDouble() ;
        System.out.println("enter height of object in m: ") ;
        double height = sc.nextDouble() ;

        Volume volumeCalc = new Volume();
        double area = volumeCalc.getArea(length, width) ;
        double volume = volumeCalc.getVolume(area, height) ;
        System.out.println("Area of the object is: " + area + "m^2");
        System.out.println("Volume of the object using single level inheritance is: " + volume + "m^3");
    }
}



// package Lab1;
// import java.util.Scanner;

// class Length {
//     public double getLength(double length){
//         return length ;
//     }
// }
// class Area extends Length {
//     public double getArea(double len, double width) {
//         return len * width;
//     }
// }

// class Volume extends Area {
//     public double getVolume(double area, double height) {
//         return area * height;
//     }
// }

// public class ques3 {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("enter length of object in m: ") ;
//         double length = sc.nextDouble() ;
//         System.out.println("enter width of object in m: ") ;
//         double width = sc.nextDouble() ;
//         System.out.println("enter height of object in m: ") ;
//         double height = sc.nextDouble() ;

//         Volume volumeCalc = new Volume();
//         Area areaCalc = new Area() ;
//         double len = areaCalc.getLength(length) ;
//         double area = volumeCalc.getArea(len, width) ;
//         double volume = volumeCalc.getVolume(area, height) ;
//         System.out.println("Area of the object is: " + area + "m^2");
//         System.out.println("Volume of the object using multilevel inheritance is: " + volume + "m^3");
//     }
// }

