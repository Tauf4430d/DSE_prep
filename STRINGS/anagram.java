import java.util.Arrays;
import java.util.HashMap;

public class anagram {
  public static void chechAna(String str, String str2) {
    if(str.length() != str2.length()) {
      System.out.println("Both the Given Strings are not Anagrams");
      return;
    }
    str.toLowerCase();
    str2.toLowerCase();

    char[] strChar = str.toCharArray();
    char[] str2Char = str2.toCharArray();

    Arrays.sort(strChar);
    Arrays.sort(str2Char);

    if(Arrays.equals(strChar, str2Char)) {
      System.out.println("The Given Strings are anagrams");
      return;
    }
    System.out.println("The Given Strings are not anagrams");
  }
  public static void main(String[] args) {
    String str = "canre";
    String str2 = "rakce";
    chechAna(str, str2);
  }
}
