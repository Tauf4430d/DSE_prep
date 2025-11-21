public class selectionSort {
  public static void selectionSort(int[] arr) {
    for(int i=0;i<arr.length-1;i++) {
      int minPos=i;
      for(int j=i+1;j<arr.length; j++) {
        if(arr[minPos] > arr[j]) minPos = j;
      }
      //swap
      int temp = arr[minPos];
      arr[minPos] = arr[i];
      arr[i] = temp;
      System.out.println("MinPos: " + minPos);
    }

    for (int i : arr) {
      System.out.println(i+ " ");
    }
  }
  public static void main(String[] args) {
    int arr[] = {-1,0,1,2,-1,4};
    selectionSort(arr);
  }
}
