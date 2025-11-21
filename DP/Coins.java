public class Coins {
  public static int ways(int[] coins, int sum) {
    int n = coins.length;

    int[][] dp = new int[n+1][sum+1];

    //For 0 sum, there is always a way, so 1.
    for(int i=0; i<n+1; i++) {
      dp[i][0] = 1;
    }

    //For 0 coins, there is no way we can do something abt it to achieve a sum.
    for(int j=1; j<sum+1; j++) {
      dp[0][j] = 0;
    }

    for(int i=1; i<n+1; i++) {
      for(int j=1; j<sum+1; j++) {
        int coin = coins[i-1];
        if(coin <= j) {// valid
          dp[i][j] = dp[i][j-coin] + dp[i-1][j];
        } else { //invalid
          dp[i][j] = dp[i-1][j];
        }
      }
    }

    return dp[n][sum];
  }
  public static void main(String[] args) {
    int[] coins = {1, 2, 3};
    int sum = 4;
    System.out.println(ways(coins, sum));
  }
}
