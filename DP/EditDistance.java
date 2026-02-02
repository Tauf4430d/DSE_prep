public class EditDistance {
  //min no of operation required to convert s1 into s2
  //Allowed operations : Addition, deletion and replacement of a character
  public static int dist(String s1, String s2) {

    int n = s1.length();
    int m = s2.length();

    int[][] dp = new int[n+1][m+1];

    //initialization
    //if s1 is empty,we need to add character the size of s2 times
    //i.e i==0
    for(int j=0; j<s2.length()+1; j++) {
      dp[0][j] = j;
    }
    
    //if s2 is empty,we need to delete character the size of s1 times
    //i.e j==0
    for(int i=0; i<s1.length()+1; i++) {
      dp[i][0] = i;
    }

    for(int i=1; i<s1.length()+1; i++) {
      for(int j=1; j<s2.length()+1; j++) {
        //characters are equal, no operation is needed.
        if(s1.charAt(i-1) == s2.charAt(j-1)) {
          dp[i][j] = dp[i-1][j-1];
        } else {//now we could do any 3 of the operations and check which on gives the minimum.
          int add = dp[i][j-1];
          int del = dp[i-1][j];
          int replace = dp[i-1][j-1];
          // The + 1 signifies that an operation has done on this level.
          // + 1 signifies that we chose the minimal operation from the three.
          dp[i][j] = Math.min(Math.min(add, replace), del) + 1;
        }
      }
    }
    return dp[n][m];
  }
  public static void main(String[] args) {
    String word1 = "intention";
    String word2 = "execution";

    System.out.println(dist(word1, word2));
  }
}
