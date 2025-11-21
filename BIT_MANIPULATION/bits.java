public class bits {
  public static int getBit(int n, int i) {
    int bitMask = 1<<i;
    return (bitMask & n) == 0 ? 0 : 1; 
  }
  public static int setBit(int n, int i) {
    int bitMask = 1<<i;
    return n|bitMask;
  }
  public static int clearBit(int n, int i) {
    int bitMask = ~(1<<i);
    return n&bitMask;
  }
  public static int updateBit(int n, int i, int j) {
    int bitMask = ~(1<<i);
    
    return (n&bitMask)|(j<<i);
  }
  public static void main(String[] args) {
    int n = 10;
    System.out.println(setBit(n, 0));
  }
}