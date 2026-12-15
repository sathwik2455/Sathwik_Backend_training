
interface DeliveryPartner {

    void deliver(String product);
}

class BlueDart implements DeliveryPartner {

    public void deliver(String product) {
        System.out.println(product + " delivered through BlueDart");
    }
}

class DTDC implements DeliveryPartner {

    public void deliver(String product) {
        System.out.println(product + " delivered through DTDC");
    }
}

class Delhivery implements DeliveryPartner {

    public void deliver(String product) {
        System.out.println(product + " delivered through Delhivery");
    }
}   

public class interfaces{

    public static void main(String[] args) {

        DeliveryPartner partner;

        partner = new BlueDart();
        partner.deliver("Laptop");

        partner = new DTDC();
        partner.deliver("Mobile");

        partner = new Delhivery();
        partner.deliver("Headphones");
    }
}

// ## **Interface – Simple Notes**

// **Definition:** An interface is a blueprint that defines what a class must do. The class provides its own implementation.

// ### **1. Important rules**

// 1. Created using the `interface` keyword.
// 2. A class uses `implements` to implement an interface.
// 3. We cannot create an interface object directly.
// 4. Interface methods are `public abstract` by default (for ordinary abstract method declarations).
// 5. Interface variables are `public static final` by default.
// 6. A class can implement multiple interfaces.
// 7. An interface can extend multiple interfaces.

// ### **2. Multiple inheritance in Java**

// **Definition:** Multiple inheritance means one child class inherits features from more than one parent class.

// For example:

// [Python Inheritance Explained: Types and Use Cases | Codecademy](https://images.openai.com/static-rsc-4/pPpBLiby17BGkWjl3Dh4vN1nxfc7PV5edC5Zc06rj85BGWHrQocgHmOUHyZlZhaEx_3ZX0UlKzBLMjli8RsuDXtviK6tKP3v82O6FuhxhrFWl_QL73GV9n3KfajzBFvvbLVpJBimMa2vlR88Zr7W6KU-mqE40tSmSTI0e_GeqKE?purpose=inline)

// Java does not support multiple inheritance through classes.

// ### **3. Why doesn't Java support multiple inheritance using classes?**

// Because of the **Diamond Problem**.

// Imagine:

// - Class A has a method `show()`.
// - Class B extends A and overrides `show()`.
// - Class C also extends A and overrides `show()`.
// - Class D tries to extend both B and C.

// Now, if D calls `show()`, which implementation should Java execute: B's or C's?

// This creates ambiguity.

// Java avoids this problem by not allowing:

// ```
// class D extends B, C {
// }
// ```

// ### **4. How does Java achieve multiple inheritance through interfaces?**

// A class can implement multiple interfaces.

// [Object Oriented Programming - Polymorphism and Interfaces | PPTX](https://images.openai.com/static-rsc-4/mEn261QTJLLpqZ3ZBKyCfVAtqQK-x4HmbJSwR0NpaDh8Q8ezoMeJhSAqIdKha7hv1PZZZ63t7rZyyAyIBZXBwYcymAqxVcBTTwleZupB6cYHtxJ484z2B2ItSvzMJ8XXE558Z4uNUjpv_CvCXW0PlmYi0mBtzSmhvKDirxJMSi4?purpose=inline)

// Example:

// ```
// interface Camera {
//     void takePhoto();
// }

// interface Music {
//     void playMusic();
// }

// class Mobile implements Camera, Music {

//     public void takePhoto() {
//         System.out.println("Taking photo");
//     }

//     public void playMusic() {
//         System.out.println("Playing music");
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         Mobile m = new Mobile();

//         m.takePhoto();
//         m.playMusic();
//     }
// }
// ```

// **Output:**

// ```
// Taking photo
// Playing music
// ```

// ### **5. Why interfaces instead of classes?**

// | Multiple inheritance using classes                  | Multiple inheritance using interfaces                      |
// | --------------------------------------------------- | ---------------------------------------------------------- |
// | Can create ambiguity with inherited implementations | Abstract method contracts don't create that same ambiguity |
// | Java doesn't allow extending multiple classes       | Java allows implementing multiple interfaces               |
// | Uses `extends`                                      | Uses `implements`                                          |

// **Important:** Interfaces can also contain default methods with implementations. If two interfaces provide conflicting default methods with the same signature, the implementing class must resolve the conflict by overriding that method.

// ### **Interview answer**

// **Q: Why does Java support multiple inheritance through interfaces but not classes?**

// Java avoids multiple inheritance through classes mainly to prevent ambiguity, particularly the Diamond Problem. Interfaces allow a class to implement multiple contracts, providing flexibility without inheriting multiple class states and implementations.

// **Remember:**

// - Single inheritance – One parent, one child.
// - Multilevel inheritance – Grandparent → Parent → Child.
// - Hierarchical inheritance – One parent, multiple children.
// - Multiple inheritance – Multiple parents, one child.
// - Java supports multiple inheritance through interfaces, not multiple classes.