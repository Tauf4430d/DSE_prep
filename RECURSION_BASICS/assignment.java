public class assignment {
  public static void totalOccurrence(int arr[], int tar, int i) {
    if(i == arr.length) return;

    if(arr[i] == tar) System.out.print(i + " ");

    totalOccurrence(arr, tar, i+1);
  }
  static String[] map = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};

  public static void convertToString(int num, StringBuilder sb) {
    if(num == 0) {
      return;
    }
    convertToString(num/10, sb);
    int curr = num%10;
    sb.append(map[curr] + " ");
  }

  public static int length(String str){
    if(str.length() == 0) return 0;

    return length(str.substring(1)) + 1;
  }

  public static int samEndSubString(String str) {
    int count = 0;
    for(int i=0; i<str.length(); i++) {
      for(int j=i; j<str.length(); j++) {
        StringBuilder sb = new StringBuilder();
        for(int k=i; k<=j; k++) {
          sb.append(str.charAt(k));
        }
        if(sb.charAt(0) == sb.charAt(sb.length()-1))  count++;
      }
    }
    return count;
  }

  public static void main(String[] args) {
    int arr[] = {3,2,4,5,6,2,7,2,2};
    //totalOccurrence(arr, 2, 0);
    // StringBuilder sb = new StringBuilder();
    // convertToString(1456, sb);
    // System.out.println(sb);
    System.out.println(samEndSubString("abca"));
  }
}
