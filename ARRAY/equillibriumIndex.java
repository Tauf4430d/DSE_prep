public class equillibriumIndex {
  public static int findEquilibrium(int[] arr) {
    int n = arr.length;
    int[] pS = new int[n];
    pS[0] = arr[0];
    int[] sS = new int[n];
    sS[n-1] = arr[n-1];

    for(int i=1; i<n; i++) {
      pS[i] = pS[i-1] + arr[i];
    }
    for(int i=n-2; i>=0; i--) {
      sS[i] = sS[i+1] + arr[i];
    }

    for(int i=0; i<n; i++) {
      if(pS[i] == sS[i]) return i;
    }
    return -1;
  }
  public static int onePassSolution(int[] arr) {
    int n = arr.length;
    int total = 0, preSum = 0;

    for(int num : arr) {
      total += num;
    }

    for(int i=0; i<n; i++) {
      if(preSum == total-preSum-arr[i]) {
        return i;
      }
      preSum += arr[i];
    }
    return -1;
  }
  public static void main(String[] args) {
    int[] arr1 = {1, 2, 0, 3};
    int[] arr = {1, 0};
    System.out.println(onePassSolution(arr1));
  }
}
