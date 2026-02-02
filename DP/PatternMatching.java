public class PatternMatching {
  static boolean match(String s, String p) {
    int n = s.length();
    int m = p.length();

    boolean[][] dp = new boolean[n+1][m+1];

    //initialisation
    //i.e, when we have no string ("") and no pattern (""), so they already match.
    dp[0][0] = true;

    //i.e, when there is no pattern(p = ""), we can't match it with string.
    for(int i=1; i<n+1; i++) {
      dp[i][0] = false;
    }

    //i.e, when we have some pattern but no string.
    for(int j=1; j<m+1; j++) {
      //cuz we can match the * with empty string(make "*" as "")
      //but we still need to check whether the remaining string matches.
      if(s.charAt(j) == '*') {
        dp[0][j] = dp[0][j-1];
      } else {//but we can't match "?" or any other sequence of character with empty string
        dp[0][j] = false;
      }
    }

     for(int i=1; i<n+1; i++) {
       for(int j=1; j<m+1; j++) {
         if(s.charAt(i-1) == p.charAt(j-1) || p.charAt(j-1) == '?' ) {
           dp[i][j] = dp[i-1][j-1];
         } else if (p.charAt(j-1) == '*') {
           dp[i][j] = dp[i-1][j] || dp[i][j-1];
         } else {
           dp[i][j] = false;
         }
       }
     }
    return dp[n][m];
  }
   public static void main(String[] args) {
    String str = "baaabab";
    String pattern = "ba*ab";
    System.out.println(match(str, pattern));
  }
}
