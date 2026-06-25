// Write a program to create a class named Student that have data members as Student_name,
//  Student_roll and Student_fee. Create a parameterized constructor that initialize the data 
// with the values provided at the time of creation of the object. Create another method named Display() to show 
// the values of the two objects. Create the two object and call the Display function.

package Lab2;

public class ques4 {
    public static void main(String[] args){
        // Creating first Student object
        StudentFee student1 = new StudentFee("Satyam Verma", 101, 15000.50);
        student1.Display();
        
        // Creating second Student object
        StudentFee student2 = new StudentFee("Rahul Sharma", 102, 12000.75);
        student2.Display();
    }
}

class StudentFee {
    String Student_name;
    int Student_roll;
    double Student_fee;

    // Parameterized Constructor
    StudentFee(String name, int roll, double fee) {
        Student_name = name;
        Student_roll = roll;
        Student_fee = fee;
    }
    void Display() {
        System.out.println("Student Name: " + Student_name);
        System.out.println("Student Roll: " + Student_roll);
        System.out.println("Student Fee: " + Student_fee);
        System.out.println("---------------------------");
    }
}
