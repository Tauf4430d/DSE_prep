public class KnapSack {
  public static int recursion(int[] val, int[] wt, int W, int n) {
    //base case
    if(n == 0 || W == 0) {
      return 0;
    }

    //valid case(i.e W <= current weight)
    if(W >= wt[n-1]) {
      int included = val[n-1] + recursion(val, wt, W-wt[n-1], n-1);
      int excluded = recursion(val, wt, W, n-1);

      return Math.max(included, excluded);
    } else { //invalid case (i.e W > current weight)
      return recursion(val, wt, W, n-1);
    }
  }
  
  public static int memoized(int[] val, int[] wt, int W, int n, int[][] arr) {
    if(n == 0 || W == 0) {
      return 0;
    }
    if(arr[n][W] != 0) {
      return arr[n][W];
    }
    if(W >= wt[n-1]) {
      int included = val[n-1] + recursion(val, wt, W-wt[n-1], n-1);
      int excluded = recursion(val, wt, W, n-1);

      arr[n][W] = Math.max(included, excluded);

      return arr[n][W];
    } else { //invalid case (i.e W > current weight)
      arr[n][W] = recursion(val, wt, W, n-1);
      return arr[n][W];
    }
  }

  public static int tabulation(int[] val, int[] wt, int W) {
    int n = wt.length;
    int[][] dp = new int[val.length+1][W+1];

    for(int i=0; i<dp.length; i++) {
      dp[i][0] = 0;
    }
    for(int j=0; j<dp.length; j++) {
      dp[0][j] = 0;
    }

    for(int i=1; i<val.length+1; i++) {
      for(int j=1; j<W+1; j++) {
        //valid case
        if(j >= wt[i-1]) {
          int included = val[i-1] + dp[i][j-wt[i-1]];
          int excluded = dp[i-1][j];

          dp[i][j] = Math.max(included, excluded);
        } else {
          dp[i][j] = dp[i-1][j];
        }
      }
    }
    return dp[n][W];
  }

  public static void main(String[] args) {
    int val[] = {15, 14, 10, 45, 30};
    int wt[] = {2, 5, 1, 3, 4};
    int W = 7;
     int[][] arr = new int[wt.length+1][W+1];
    System.out.println(recursion(val, wt, W, wt.length));
    System.out.println(tabulation(val, wt, W));
  }
}
