import java.util.Scanner;

// Common interface for payment
interface Payment {
    void processPayment();  // method to be overridden
}

// CreditCard class
class CreditCard implements Payment {
    double amount;

    CreditCard(double amount) {
        this.amount = amount;  // using this keyword
    }

    @Override
    public void processPayment() {
        double charge = this.amount * 0.02;
        System.out.println("Processing Rs." + this.amount + " via Credit Card. 2% charge applied (+" + charge + ").");
    }
}

// PayPal class
class PayPal implements Payment {
    double amount;

    PayPal(double amount) {
        this.amount = amount;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Rs." + this.amount + " via PayPal. No extra charges applied.");
    }
}

// UPI class
class UPI implements Payment {
    double amount;

    UPI(double amount) {
        this.amount = amount;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Rs." + this.amount + " via UPI. Cashback of Rs.10 applied.");
    }
}

// Main test class
public class OnlinePaymentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the amount to pay: Rs.");
        double amount = sc.nextDouble();

        System.out.println("\nSelect Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. PayPal");
        System.out.println("3. UPI");
        System.out.print("Your choice: ");
        int choice = sc.nextInt();

        Payment payment; // interface reference (dynamic dispatch)

        switch (choice) {
            case 1:
                payment = new CreditCard(amount); // dynamic dispatch
                break;
            case 2:
                payment = new PayPal(amount);
                break;
            case 3:
                payment = new UPI(amount);
                break;
            default:
                System.out.println("Invalid choice! Defaulting to PayPal.");
                payment = new PayPal(amount);
        }

        payment.processPayment(); // runtime method dispatch
        sc.close();
    }
}
