public class transpose {
  public static void transpose(int[][] mat) {
    int ans[][] = new int[mat[0].length][mat.length];
    for (int i = 0; i < mat.length; i++) {
      for (int j = 0; j < mat[0].length; j++) {
        ans[j][i] = mat[i][j];
      }
    }
    for (int i = 0; i < ans.length; i++) {
      for (int j = 0; j < ans[0].length; j++) {
        System.out.print(ans[i][j] + "  ");
      }
      System.out.println();
    }
  }
  public static void main(String[] args) {
    int mat[][] = {{10,20,30,40},
                  {15,25,35,45},
                  {27,29,37,48},
                  {32,33,39,50}};
    transpose(mat);
  }
}
