import java.util.*;

public class CatalansNumber {
  static int catRecurison(int n) {
    if(n == 1 || n == 0) return 1;
    
    int ans = 0;

    for(int i=0; i<n; i++) {
      ans += catRecurison(i) * catRecurison(n-i-1);
    }
    return ans;
  }

  public static int catMemoized(int n, int[] dp) {
    if(n == 1 || n == 0) {
      return 1;
    }
    if(dp[n] != -1) {
      return dp[n];
    }

    int ans = 0;
    for(int i=0; i<n; i++) {
      ans += catMemoized(i, dp) * catMemoized(n-i-1, dp);
    }
    return dp[n] = ans;
  }

  public static int catTabulation(int n) {
    int[] dp = new int[n+1];

    //initialisation(C0 and C1 = 1).
    dp[0] = dp[1] = 1;

    //outer loop is for filling the dp array. i.e. we need the final answer(dp[n]);
    for(int i=2; i<=n; i++) {
      //this loop is for calculating ith Catalan number.
      for(int j=0; j<i; j++) {
        dp[i] += dp[j] * dp[i-j-1];
      }
    }
    return dp[n];
  }

  public static int countBST(int nodes) {
    int dp[] = new int[nodes+1];

    dp[0] = dp[1] = 1;

    for(int i=2; i<=nodes; i++) {
      for(int j=0; j<i; j++) {
        //left --> left subtree ways 
        int left = dp[j];
        //right --> right subtree ways 
        int right = dp[i-j-1];
        dp[i] += left*right;
      }
    }
    return dp[nodes];
  }

  public static void main(String[] args) {
    // int[] dp = new int[6];
    // Arrays.fill(dp, -1);
//    System.out.println(countBST(4));
    PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
    pq.add(5);
    pq.add(4);
    pq.add(6);
    System.out.println(pq);
  }
}
