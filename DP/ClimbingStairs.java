class ClimbingStairs {

  //normal recursion
  public static int ways(int n) {
    if(n == 0) {
      return 1;
    }
    if(n < 0) {
      return 0;
    }
    return ways(n-1) + ways(n-2);
  }
  //Using Memoization
  public static int memoWays(int n, int[] arr) {
    if(n == 0) {
      return 1;
    }
    if(n < 0) {
      return 0;
    }
    if(arr[n] != 0) {
      return arr[n];
    }
    arr[n] = memoWays(n-1, arr) + memoWays(n-2, arr);

    return arr[n];
  }
  //using Tabulation
  public static int tableWays(int n) {
    int[] dp = new int[n+1];

    dp[0] = 1;
    dp[1] = 1;
    
    for(int i=2; i<=n; i++) {
      dp[i] = dp[i-1] + dp[i-2];
    }
    return dp[n];
  }

  public static void main(String[] args) {
    System.out.println(ways(5));
    System.out.println(memoWays(5, new int[6]));
    System.out.println(tableWays(5));
  }
}