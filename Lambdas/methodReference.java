import java.io.IO;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.DoubleUnaryOperator;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.Supplier;

//if our lambda(abstract method implementation) is going to just "refer" a method of a class
//we can use method Reference syntax for our lambda
public class methodReference {
  public static void main(String[] args) {
    //Instead of the below we have used the method Reference syntax.
    // IntBinaryOperator max = (a, b) -> Math.max(a, b);
    IntBinaryOperator max = Math::max;

    //There are four types of Method reference
    //1.static 2.unbound 3.bound 4.constructor

    //Static is calling the static methods of a class. it should be represented as follows
    //  RefType::staticMethod
    DoubleUnaryOperator sqrt = Math::sqrt;
    
    //Unbound is method that doesn't take any argument(Note here length() function takes "NO" argument)
    //RefType::instanceMethod
    Function<String, Integer> toLength = String::length;//the object is yet to be determined when toLength is called, so unbound

    //Bound is the object is defined in the method reference itself
    //expr::instanceMethod; expr is the expression returning an object
    Consumer<String> printer = System.out::println;//out is the object

    //Constructor is reference to the constructor of a class, Diamond operator is not necessary
    //Supplier<List<String>> newListOfStrings = () -> new ArrayList<>();
    Supplier<List<String>> newListOfStrings = ArrayList::new;
  }
}
