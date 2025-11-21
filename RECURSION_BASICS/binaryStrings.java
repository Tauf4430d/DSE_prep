public class binaryStrings {
  public static void printBinaryStrings(int n, int lastPlace, String str) {
    if(n == 0) {
      System.out.println(str);
      return;
    }
    printBinaryStrings(n-1, 0, str+"0");
    if(lastPlace == 0) {//lastPlace is not 1. so, there won't be any 
      printBinaryStrings(n-1, 1, str+"1");//consecutive ones (1).
    }
  }
  public static void main(String[] args) {
    printBinaryStrings(5, 0, new String());
  }
}