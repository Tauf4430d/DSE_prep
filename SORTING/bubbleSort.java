public class bubbleSort {
  public static void bubbleSort(int arr[]) {
    int swap = 0;
    for(int i=0;i<arr.length-1;i++) {
      for(int j=0;j<arr.length-1-i;j++) {
        if(j>0 && swap == 0) {
          System.err.println("Exited Prematurely");
          return;
        }
        if(arr[j] > arr[j+1]) {
          int temp = arr[j];
          arr[j] = arr[j+1];
          arr[j+1] = temp;
          swap++;
        }
      }
    }
    for (int i=0;i<arr.length;i++) {
      System.out.print(arr[i]+" ");
    }
  }
  public static void main(String[] args) {
    int arr[] = {1,2,3,4,5};
    bubbleSort(arr);
  }
}