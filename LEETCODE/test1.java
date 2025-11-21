import java.util.ArrayList;
import java.util.List;

public class test1 {
  public static List<String> builder(int n) {
        StringBuilder str = new StringBuilder();
        for(int i=0; i<n; i++) {
            str.append('.');
        }
        List<String> str1 = new ArrayList<>();
        for(int i=0; i<n; i++) {
            str1.add(str.toString());
        }
        return str1;
    }
  public static void main(String[] args) { 
    List<List<String>> ans = new ArrayList<>();
    ans.add(builder(3));
    ans.add(builder(4));
    System.out.println(ans);
  }
}
