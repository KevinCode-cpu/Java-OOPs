// write a program in java to illustrate values of three constructor i.e. default, parametrized, and copy constructor 

package Lab2;

// Demonstrate default, parameterized and copy constructors
class Student {
    String name;
    int age;

    // 1. Default Constructor
    Student() {
        name = "Unknown";
        age = 0;
    }

    // 2. Parameterized Constructor
    Student(String n, int a) {
        name = n;
        age = a;
    }

    // 3. Copy Constructor
    Student(Student other) { // object as a parameter 
        name = other.name;
        age = other.age;
    }

    void display(String a) {
        System.out.println(a + " -> Name: " + name + ", Age: " + age);
    }
}

public class ques3 {
    public static void main(String[] args) {
        // Using Default Constructor
        Student s1 = new Student();
        s1.display("Default");

        // Using Parameterized Constructor
        Student s2 = new Student("Alice", 21);
        s2.display("Parameterized");

        // Using Copy Constructor (copying s2 into s3)
        Student s3 = new Student(s2);
        s3.display("Copy");
    }
}