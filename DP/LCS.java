import java.util.Arrays;

public class LCS {
  public static int recursion(String str1, String str2, int n, int m) {
    if(n == 0 || m == 0) {
      return 0;
    }
    //both characters are equal,(we go linear, there is no branch)
    if(str1.charAt(n-1) == str2.charAt(m-1)) {
      return 1 + recursion(str1, str2, n-1, m-1);
    } else {//if not equal we branch both the choices of string.
      return Math.max(recursion(str1, str2, n-1, m), recursion(str1, str2, n, m-1));
    }
  }

  public static int memoized(String s1, String s2, int n, int m, int[][] dp) {
    if(n == 0 || m == 0) {
      return 0;
    }

    if(dp[n][m] != -1) return dp[n][m];

    if(s1.charAt(n-1) == s2.charAt(m-1)) {
      return dp[n][m] =  1 + memoized(s1, s2, n-1, m-1, dp);
    } else {
      return dp[n][m] =  Math.max(memoized(s1, s2, n-1, m, dp), memoized(s1, s2, n, m-1, dp));
    }
  }

  public static int tabulation(String s1, String s2, int n, int m) {
    int[][] dp = new int[n+1][m+1];

    //For no length in str2, there is no common subsequence
    for(int i=0; i<n+1; i++) {
      dp[i][0] = 0;
    }

    //For no length in str1, there is no common subsequence
    for(int j=0; j<m+1; j++) {
      dp[0][j] = 0;
    }

    for(int i=1; i<n+1; i++) {
      for(int j=1; j<m+1; j++) {
        //Both characters are equal so single branch of calls.
        if(s1.charAt(i-1) == s2.charAt(j-1)) {
          dp[i][j] = dp[i-1][j-1] + 1;
        } else {// characters differ, so we take both reduction possibilities.
          dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
        } 
      }
    }
    return dp[n][m];
  }

  public static int LongestCommonSubstring(String s1, String s2, int n, int m, int[][] dp) {
    if(n == 0 || m == 0 ) return 0;

    int res = 0;
    for(int i=1; i<=n; i++) {
      for(int j=1; j<=m; j++) {
        if(s1.charAt(i-1) == s2.charAt(j-1)) {
          dp[i][j] = 1 + dp[i-1][j-1];
          res = Math.max(res, dp[i][j]);
        } else {
          dp[i][j] = 0;
        }
      }
     }
    return  res;
  }

  public static void main(String[] args) {
    String str1 = "abcdge";
    String str2 = "abcdg";
    // System.out.println(recursion(str1, str2, str1.length(), str2.length()));

    int[][] dp = new int[str1.length()+1][str2.length()+1];

      for (int[] ints : dp) {
          Arrays.fill(ints, -1);
      }
      // System.out.println(memoized(str1, str2, str1.length(), str2.length(), dp));
//    System.out.println(tabulation(str1, str2, str1.length(), str2.length()));
    System.out.println(LongestCommonSubstring(str1, str2, str1.length(), str2.length(), dp));
  }
}
