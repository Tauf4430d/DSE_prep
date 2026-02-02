import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

/*
This notes help to understand how to use lambda expression in java.
*/
class PredicateExample {

  //functional Interfaces in methods.
  public static void isPrime(List<Integer> list) {
    Predicate<Integer> isPrimeOrNot = i -> {
      for(int j=2; j<=i/2; j++) {
        if(i%j == 0) return false;
      }
      return true;
    };
    for(Integer num : list){
      System.out.println(num + " is Prime: " + isPrimeOrNot.test(num));
    }
  }
  static Supplier<Integer> foo() {
    int x = 10;
    Supplier<Integer> s = () -> x;
    return s;
  }
  public static void main(String[] args) {
    //Predicate class is a functional interface with only one abstract method "test".
    Predicate<String> predicate = s -> s.equalsIgnoreCase("NUL");
    // System.out.println(predicate.test("nacho"));

    Predicate<Integer> isGreaterThan10 = i -> i > 10;
    Predicate<Integer> isEven = i -> (i % 2) == 0;

    Predicate<Integer> isGreaterThan10AndEven = isGreaterThan10.and(isEven);
    Predicate<Integer> isGreaterThan10OrEven = isGreaterThan10.or(isEven);

    // System.out.println(isGreaterThan10AndEven.test(11));
    // System.out.println(isGreaterThan10OrEven.test(11));

    // isPrime(Arrays.asList(2,3,4,5,6,7));

    // FunctionalInterfaceExample<Integer> example = i ->   System.out.println(i);
    // example.exampleTest(5);
    // int total = example.add(5, 1);
    // System.out.println(total);

    Consumer<String> consumer = i -> System.out.println(i);

    //lambdas can "capture"(read only) local variable in enclosing scope that are final or effectively final.
    //effectively final being; declaring and assigning and never reassigning. the compiler treats this variable 
    //as final. cuz lambdas capture values and not variables. final variable are in fact just values.

    Random random = new Random(314L);
    Supplier<Integer> newRandom = () -> random.nextInt(10);
    // the lambda above captures a local variable that is effectively final
    //random = new Random(); this won't be possible
    for(int i=0; i<2; i++)
      System.out.println(newRandom.get());

    int x = 10;//effectively final
    Supplier<Integer> suppX = () -> x;
    System.out.println(suppX.get());
    // x = 20; if there were allowed what should suppX.get should return??;
    //Lambdas capture local variables by value, but fields by reference. 
    //“Why must captured variables be effectively final?”
    //“Because local variables live on the stack, lambdas may outlive the stack frame, so Java captures values — not variables — and therefore requires immutability.”
    //lambdas have a "this" reference so they can have reference for the fields even if they change.
  }
}