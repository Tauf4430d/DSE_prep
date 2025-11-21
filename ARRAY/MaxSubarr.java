public class MaxSubarr {
  public static int subar(int arr[]) {// O(n^3)
    int sum = 0;
    for (int i = 0; i < arr.length; i++) {
      for (int j = i; j < arr.length; j++) {
        int curr = 0;
        for (int k = i; k <= j; k++) {
          curr += arr[k];
        }
        if (curr > sum) {
          sum = curr;
        }
      }
    }
    return sum;
  }

  public static int prefix_method(int arr[]) {//O(n^2)
    int[] prefix = new int[arr.length];
    prefix[0] = arr[0];
    int sum = 0;
    for (int i = 1; i < arr.length; i++) {
      prefix[i] = prefix[i - 1] + arr[i];
    }
    for (int i = 0; i < arr.length; i++) {//i is starting index
      for (int j = i; j < arr.length; j++) {//j is ending index for the subarr
        int curr = (i==0) ? prefix[j] :prefix[j] - prefix[i - 1];//edge case (i==0)
        if (curr > sum) {// above condition says that take out the contribution before the starting index . i.e i-1;
          sum = curr;
        }
      }
    }
    return sum;
  }

  public static void kadanes(int arr[]) { // O(n)
    int cs = 0;
    int ms = Integer.MIN_VALUE; // Start with the smallest possible value

    for (int i = 0; i < arr.length; i++) {
        cs += arr[i];
        ms = Math.max(ms, cs); // Update ms before resetting cs
        if (cs < 0) {
            cs = 0; // Reset cs to 0 if it becomes negative
        }//resetting means we start a new subarr from next index , as resetting is done at last in loop
    }//if not resetting we're extending our subarry.
    System.out.println("Max: " + ms);
}


  public static void main(String args[]) {
    int arr[] = { 1, -2, 6, -1, 3 };
    kadanes(arr);
  }
}
