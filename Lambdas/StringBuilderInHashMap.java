import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StringBuilderInHashMap {
  public static void main(String[] args) {
    List<StringBuilder> list = Arrays.asList(new StringBuilder("Hello"), new StringBuilder("how"));
    StringBuilder sb = new StringBuilder();
    Set<StringBuilder> set = new HashSet<>(list);
    set.add(sb);
    System.out.println(set.contains(sb));//true
    sb.append("oops");
    System.out.println(set.contains(sb));//false;
  }
}
