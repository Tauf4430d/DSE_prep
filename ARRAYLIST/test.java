public class test {
  public static int tes(int arr[]) {
    int n = arr.length, total = 0;
        int[] leftM = new int[n];
        int[] rightM = new int[n];
        leftM[0] = arr[0];
        for(int i=1; i<n; i++) {
            int s = Math.max(arr[i], arr[i-1]);
            leftM[i] = s;
            System.out.print(leftM[i] + " ");
        }
        System.out.println();
        rightM[n-1] = arr[n-1];
        for(int i=n-2; i>=0; i--) {
            rightM[i] = Math.max(arr[i], arr[i+1]);
            System.out.print(leftM[i] + " ");
        }
        for(int i=0; i<n; i++) {
            total += (Math.min(leftM[i], rightM[i])) - arr[i];
        }
        return total;
  }
  public static void main(String[] args) {
    int arr[] = {4, 2, 0, 6,3, 2, 5};
    System.out.println();
    System.out.println(tes(arr));
  }
}
