@FunctionalInterface//not necessary
public interface  FunctionalInterfaceExample <T>{
  public abstract void exampleTest(T t);
  public static void justPrint() {
    System.out.println("Hello");
  }
  public default int add(Integer a, Integer b) {
    return a + b;
  }
}
