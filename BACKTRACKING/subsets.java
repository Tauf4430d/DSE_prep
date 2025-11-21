public class subsets {
  public static void subset(String str, String sb, int i) {
    if(i == str.length()) {
      System.out.println(sb);
      return;
    }
     subset(str, sb+str.charAt(i), i+1);
    subset(str, sb, i+1);
  }

  public static void main(String[] args) {
    String str = "abc";
    subset(str,new String(), 0);
  }
}