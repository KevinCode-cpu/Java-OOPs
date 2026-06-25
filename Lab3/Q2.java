package Lab3;
public class Q2 {
    public static void main(String args[]){
        bike b = new bike();
        b.gearup();
        b.color();

        System.out.println(Vehicles.min_speed);
    }
}

interface Vehicles{  
    public int min_speed = 20; // bydefault variable under interface are static
    public void gearup();  // by default all the methods are abstract and public
    public void color();
}

// extends is used for class and interface both but implements is used only for interface

// implements are used after extends

class bike implements Vehicles{ // class can implement multiple interfaces but can extend only one class
    public void gearup(){
        System.out.println("gear up");
    }
    public void color(){
        System.out.println("color is red");
    }
}