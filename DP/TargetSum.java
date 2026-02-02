public class TargetSum {
  public static boolean sum(int[] val, int target) {
    int n = val.length;
    boolean[][] dp = new boolean[n+1][target+1];
    //Here i ==> no of items and j ==> targetSum; 
    //For target Sum as 0, it doesn't matter how many items we have, we can always have a subset
    //for that condition, which is null set(which adds up to zero).
    for(int i=0; i<=n; i++) {
      dp[i][0] = true;
    }

    //For 0 items, it doesn't matter what is target sum cuz we can never achieve
    //the target sum as we don't have any items.
    //Why (j=1)?? cuz 0,0 is true ==> i.e. for 0 items there is a one way to get target sum zero.
    for(int j=1; j<=target; j++) {
      dp[0][j] = false;
    } 

    for(int i=1; i<n+1; i++) {
      for(int j=1; j<target+1; j++) {
        int v = val[i-1];
        //valid and include
        if(j >= v && dp[i-1][j-v] == true) {
          dp[i][j] = true;
        }
        //both valid and invalid exclude
        //why not separate the valid and invalid cases like we did in 0-1 knapsack??
        //cuz there we need value for every cell, here we already initialized the array with false,
        //so the false case doesn't need to be handled and both valid and invalid exclude are handled together.
        else if(dp[i-1][j] == true) {
          dp[i][j] = true;
        }
      }
    }
//    print(dp);
    return dp[n][target];
  }
  public static void print(boolean[][] dp) {
    for (int i = 0; i < dp.length; i++) {
      for (int j = 0; j < dp[0].length; j++) {
        System.out.print(dp[i][j] + " ");
      }
      System.out.println();
    }
  }
  public static void main(String[] args) {
    int[] val = {4, 2, 7, 1, 3};
    int target = 10;
    System.out.println(sum(val, target));
  }
}
