public class palindrome {
  public static void palindrome(String str) {
    for (int i = 0; i < str.length()/2; i++) {
      if(str.charAt(i) != str.charAt(str.length()-1-i)) {
        System.out.println("The Given String is not a palindrome");
        return;
      }
    }
    System.out.println("The Given String is a Palindrome");
  }
  public static void main(String[] args) {
    String str = "racecear";
    palindrome(str);
  }
}