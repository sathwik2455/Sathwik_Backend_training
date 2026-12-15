
class Payment {

    // Compile-time polymorphism (Overloading)
    void pay(int amount) {
        System.out.println("Cash payment: " + amount);
    }

    void pay(String upiId, int amount) {
        System.out.println("UPI payment: " + amount);
    }

    void pay(long cardNumber, int amount) {
        System.out.println("Card payment: " + amount);
    }
}

// Runtime polymorphism (Overriding)
class Credit extends Payment {

    @Override
    void pay(int amount) {
        System.out.println("Credit card payment");
    }
}

class Debit extends Payment {

    @Override
    void pay(int amount) {
        System.out.println("Debit card payment");
    }
}

class UPI extends Payment {

    @Override
    void pay(int amount) {
        System.out.println("UPI payment");
    }
}

public class polymorphism {

    public static void main(String[] args) {

        // Compile-time polymorphism
        Payment p = new Payment();

        p.pay(20);
        p.pay("sathwik@upi", 100);
        p.pay(345L, 20000);

        System.out.println("------ Runtime ------");

        // Runtime polymorphism
        Payment obj;

        obj = new Credit();
        obj.pay(62);

        obj = new Debit();
        obj.pay(29);

        obj = new UPI();
        obj.pay(200);
    }
}


//polymorphism means one thing has many forms
// in java the same method name can perform different operations
// example: UPI payment pay using upi
// credict card :  pay using credict card
// debit card : pay using debit card
// same method name but different behaviours


// types of polymorphism

// compile time polymorphism

// runtime polymorphism

// compile time : it is also called method overloading same method name but different parameters

// runtime : it is also called method over riding parent reference is refered to child object 

// and the overidden method is selected at runtime


