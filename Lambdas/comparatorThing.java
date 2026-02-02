import java.util.Comparator;

public class comparatorThing {
  public static void main(String[] args) {
    Comparator<String> lengthComparator = Comparator.comparing(String::length);
    int str = lengthComparator.compare("null", "null");
    // System.out.println(str);
    Comparator<Integer> max = (a, b) -> Integer.compare(a, b);
    int maximum = max.compare(4, 43);
    System.out.println(max);
  }
}
