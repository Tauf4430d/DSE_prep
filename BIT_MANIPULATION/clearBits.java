public class clearBits {
  public static int clearIthBits(int n, int i) {
    int bitMask = (~0)<<i;
    return bitMask & n;
  }
  public static int clearRange(int n, int x, int y) {
    int leftMask = (~0)<<(y+1);  
    int rightMask  = 0;
    while(x > 0) {

    }
  }
  public static void main(String[] args) {
    int n = 15;
    System.out.println(clearIthBits(n, 4));
  }
}
