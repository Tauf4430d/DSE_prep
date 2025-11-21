public class quickSort {
  public static void quicksort(int arr[], int si, int ei) {
    if(si >= ei) return;

    int pIdx = partition(arr, si, ei);//sort current element according to current pivot
    quicksort(arr, pIdx+1, ei);// to sort elements that are after pivot
    quicksort(arr, si, pIdx-1);//left part i.e to sort the elements before pivot
  }
  public static int partition(int arr[], int si, int ei) {
    int pivot = arr[ei];
    int i = si -1;//relative to all subarrays to have a negative start so that when positioning it correctly places elements

    for(int j=si; j<=ei; j++) {
      if(arr[j] < pivot) {
        i++; //correcting index to position the small value b4 pivot
        int temp = arr[i];
        arr[i] = arr[ei];// arr[ei] i.e pivot 
        arr[ei] = temp; // this should be focused 
      }
    }//till now the element smaller than pivot has been positoned in front
    //but still the pivot is in the end of the array. so now positoning the 
    //pivot to it's right index using the i index

    i++;
    int temp = arr[i];
    arr[i] = arr[ei];
    arr[ei] = temp;

    return i;//i is in the position of the pivot.
  }
  public static void main(String[] args) {
    int arr[] = {6,3,9,8,2,5,-4};
    quicksort(arr, 0, arr.length-1);
    for (int i =0 ;i<arr.length; i++) {
      System.out.print(arr[i] + " ");
    }
  }
}