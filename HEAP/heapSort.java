public class heapSort {
  public static void heapS(int arr[]) {
    int n= arr.length;
    //Step 1: Build maxHeap(for ascending) (building means rearranging the arr)
    for(int i=n/2; i>=0; i--) {
      heapify(arr, i, n);
    }
    
    //Step 2: Push the largest at end and swap and heapify with reduced sized(n--)(reducing is only for heapify function, we don't edit the arr)
    for(int i=n-1; i>=0; i--) {
      //swap first/largest at end
      int temp = arr[0];
      arr[0] = arr[i];
      arr[i] = temp;

      //heapify with reduced stuff
      heapify(arr, 0, i);
      //above we use 0, cuz we need largest for each time and the largest will lie around there(in the first three nodes)
    }
  }
  public static void heapify(int arr[], int idx, int size) {
    int left = (2*idx)+1;
    int right = (2*idx)+2;
    int maxIdx = idx; 

    if(left < size && arr[left] > arr[maxIdx]) maxIdx = left;
    if(right < size && arr[right] > arr[maxIdx]) maxIdx = right;

    if(maxIdx != idx) {
      int temp = arr[idx];
      arr[idx] = arr[maxIdx];
      arr[maxIdx] = temp;

      heapify(arr, maxIdx, size);
    }
  }
  public static void main(String[] args) {
    int arr[] = {5, 4, 3, 2, 1};
    heapS(arr);
    for (int i = 0; i < arr.length; i++) {
    System.out.print(arr[i] + " ");
    }
  }
}
