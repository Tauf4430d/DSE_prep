public class Assignment {
  //Maximum Balanced String Partitions We have balancedstring str of size N with an equal number of L and R,the task is to find a maximum number X, such that a given string can be partitioned into X balanced substring.Astring is called to be balanced if the number of ‘L’s in the string equals the number of ‘R’s
  public static int balancedStringSplit(String str) {
    int n = str.length();
    int l = 0, r =0, count = 0;

    //the thing done below is not for all possible substrings,as in the question it is mentioned the "partition" of the strings that are substrings and have equal no of 'L' and 'R'. Be Very careful with these words the main word here is "partitioned" and not substrings.

    for (int i = 0; i < n; i++) {
      if(str.charAt(i) == 'L') {
        l++;
      }
      else if (str.charAt(i) == 'R') {
        r++;
      }
      if(l == r) {
        count++;
      }
    }
    return count;
  }
  public static void main(String[] args) {
    
    String str = "LRRRRLLRLLRL";
    System.out.println(balancedStringSplit(str));
  }
}
