// write a program to calc area of a circle where radius is given and pie = 3.14 in static block

package Lab1;

import java.util.Scanner;

class ques1 {
    static double pie;
    static {
        pie = 3.14;
        System.out.println("Static block executed, pie initialized to " + pie);
    }

    public static double areaOfCircle(double radius) {
        return pie * radius * radius;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter radius : ");
        double radius = sc.nextDouble();
        double area = areaOfCircle(radius);
        System.out.println("Area of circle with radius " + radius + " is: " + area);
        sc.close();
    }
}