
abstract class Payments {

    abstract void pay();

    void message() {
        System.out.println("Payment processing");
    }
}

class UPI extends Payments {

    @Override
    void pay() {
        System.out.println("Payment through UPI");
    }
}

public class abstraction {

    public static void main(String[] args) {

        Payments p = new UPI();

        p.pay();
        p.message();
    }
}

// abstraction in java is process of hiding the implementation details and showing the 
// essential features to the user
// example ATM enter pin enter amount recieve cash

// we achieve abstraction in java using two ways
// 1. Abtsract class
// 2. interfaces


// Upcasting means converting a child class reference into a parent class reference.

// Example:

// Car c = new BMW();

// Here, BMW is the child class and Car is the parent class.

// Remember: Child object → Parent reference = Upcasting.