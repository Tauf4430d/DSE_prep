public class gridWays {
  public static int gridWays(int n, int row, int col) {
    if(row == n-1 && col == n-1) {//reached the last cell so, it is 'a' way to traverse.
      return 1;
    }else if(row == n || col == n) {//reached the outer grid either the down way or right way
      return 0;
    }
    // totalways = ways by going down + ways by going right
    return gridWays(n, row+1, col) + gridWays(n, row, col+1);
  }
  public static void main(String[] args) {
    int n =3; 
    System.out.println(gridWays(n, 0, 0));;
  }
  
}
