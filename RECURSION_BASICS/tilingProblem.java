public class tilingProblem {
  public static int tiling(int n) {
    if(n == 0 || n == 1) {
      return 1;//there is a way to place tile when n is zero or one.
    }
          //vertical  + horizontal
    return tiling(n-1) + tiling(n-2);
  }
  public static void main(String[] args) {
    System.out.println(tiling(5));
  }
}
