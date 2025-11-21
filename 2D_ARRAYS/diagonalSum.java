public class diagonalSum {
  public static int dSum(int[][] mat) {
    int sum = 0;
    //idiocracy code O(n^2)
    // for(int i=0;i<mat.length;i++){
    //   for(int j=0;j<mat[0].length;j++) {
    //     if(i==j) sum+=mat[i][i];
    //     else if(i+j == mat.length-1) sum+=mat[i][j];
    //   }
    // }

    for(int i=0;i<mat.length;i++) {
      //pd
      sum+=mat[i][i];
      //sd
      if(i != mat.length-1-i) sum+=mat[i][mat.length-i-1];
    }
    return sum;
   }
  public static void main(String[] args) {
    int mat[][] = {{0,1,2},{3,4,5},{6,7,8}};
    System.out.println(dSum(mat));
  }
}
