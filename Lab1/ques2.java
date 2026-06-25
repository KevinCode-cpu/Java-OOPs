// write a java programm to create a class named as Bank account , which contains instance customer name, phone no., age and static block(
// Bank name, interest rate ). Provide the member function getDetails() ans showDetails() Now Create the multiple object for different customers who have 
// their account in their account in that  bank and show their details.

package Lab1;
import java.util.Scanner;

class BankAccount {
    String customerName;
    String phoneNo;
    int age;
    double interest;

    static String bankName;
    static double interestRate;

    static {
        bankName = "SBI Central Bank";
        interestRate = 3.5;
    }

    void getDetails() {
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Enter Customer Details ---");
        System.out.print("Enter Name: ");
        customerName = sc.nextLine();
        System.out.print("Enter Phone No: ");
        phoneNo = sc.nextLine();
        System.out.print("Enter Age: ");
        age = sc.nextInt();
        System.out.println("enter Principle Amount: ");
        double principle = sc.nextDouble();
        interest = (principle * interestRate * age) / 100;
    }

    void showDetails() {
        System.out.println("Bank: " + bankName);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Customer: " + customerName);
        System.out.println("Phone: " + phoneNo);
        System.out.println("Age: " + age);
        System.out.println("Interest for the period: " + interest);
        System.out.println("----------------------------");
    }
}

public class ques2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many customers do you want to add? ");
        int n = sc.nextInt();

        BankAccount[] accounts = new BankAccount[n];

        for (int i = 0; i < n; i++) {
            accounts[i] = new BankAccount();
            accounts[i].getDetails();
        }

        System.out.println("\nDisplaying All Account Details:");
        for (int i = 0; i < n; i++) {
            accounts[i].showDetails();
        }
    }
}


