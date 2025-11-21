public class subarr {
  public static void subar(int arr[]) {
    for (int i = 0; i < arr.length; i++) {
      for (int j = i; j < arr.length; j++) {
        for (int k = i; k <= j; k++) {
          System.out.print(arr[k]+ " ");
        }
        System.out.println();
      }
    }
  }

  public static void main(String args[]) {
    int arr[] = { 4,2,2,6,4 };
    subar(arr);
  }
}
