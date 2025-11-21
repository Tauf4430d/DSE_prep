public class pairs {
  public static void reverse(int arr[]) {
    for (int i = 0; i < arr.length - 1; i++) {
      for (int j = i + 1; j < arr.length; j++) {
        System.out.print("(" + arr[i] + ", " + arr[j] + ")");
      }
      System.out.println();
    }
  }

  public static void main(String args[]) {
    int marks[] = { 1, 2, 3, 4, 5 };
    reverse(marks);
  }
}
