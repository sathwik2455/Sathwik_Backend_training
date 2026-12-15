import java.util.ArrayList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class lamda {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(5);
        numbers.add(9);
        numbers.add(8);
        numbers.add(1);
        // numbers.forEach((n)->{
        //     System.out.println(n);
        // });
        Consumer<Integer> method = ((n) -> {System.out.println(n*2);});
        numbers.forEach(method);



        BiConsumer<Integer, Integer> add = (a, b) -> {
            System.out.println(a + b);
        };

        add.accept(10, 20);
        add.accept(30, 40);
        add.accept(50, 60);
    }
}


// lamda expressions are short block of code that takes in parameters and returns a value
// lamdas look same like methods but they dont need a name 
// they can be written inside a method body

// SYNTAX IS

// parameter -> expression

// to use more than one parammeter wrap them in parantheses


//(paramter1,parameter2) -> expression

// they are simple expressions which returns a value

// (parameter1, parameter2) -> {
//   // code block
//   return result;
// }


