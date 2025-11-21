public class insertion {
  public static void insertionSort(int[] arr) {
    for(int i=1; i<arr.length; i++) {
      int curr = arr[i];
      int prev = i-1;
      while (prev >= 0 && arr[prev] > curr) {//finding out the right place to fit
        arr[prev+1] = arr[prev];              // the  element and pushing the 
        prev--;                               //larger element to the front
      }
      arr[prev+1] = curr;//placing the element at right place
    }
    for (int i : arr) {
      System.out.println(i+ " ");
    }
  }
  public static void main(String[] args) {
    int arr[] = {5,4,3,2,1};
    insertionSort(arr);
  }
}
