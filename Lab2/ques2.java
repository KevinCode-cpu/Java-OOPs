// write a program to illustrate that overloading happens in both same class as wll as in the child class also,
//  but overriding happens only in child class 

package Lab2;

class Parent {
    // Overloading within the same class
    void display(int a) {
        System.out.println("Parent: Overloaded method with int " + a);
    }

    void display(String b) {
        System.out.println("Parent: Overloaded method with String " + b);
    }

    // Method to be overridden
    void show() {
        System.out.println("Parent: Original show method");
    }
}

class Child extends Parent {
    // Overloading a parent method in the child class
    void display(double c) {
        System.out.println("Child: Overloaded method with double " + c);
    }

    // Overriding the parent method
    @Override
    void show() {
        System.out.println("Child: Overridden show method");
    }
}

public class ques2 {
    public static void main(String[] args) {
        Child obj = new Child();

        // Illustrating Overloading
        obj.display(10);      // From Parent (int)
        obj.display("Java");  // From Parent (String)
        obj.display(5.5);     // From Child (double)

        // Illustrating Overriding
        obj.show();           // Calls Child's version, not Parent's
    }
}