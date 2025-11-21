public class mergeSort {
  public static void mSort(int arr[], int si, int ei) {
    if(ei <= si) {//base case
      return;
    }
    int mid = si + (ei-si) /2;

    mSort(arr, si, mid);
    
    mSort(arr, mid+1, ei);

    merge(arr, si, mid, ei);
  }
  public static void merge(int arr[], int si, int mid, int ei) {
    
    int temp[] = new int[ei-si+1];//the number of elements between si and ei and plus 1.
    int i = si, j = mid+1, k = 0;
    while (i <= mid && j <= ei) {
      if(arr[i] < arr[j]) {
        temp[k] = arr[i];
        i++;
        
      }else{
        temp[k] = arr[j];
        j++;
      }
      k++;
    }

    //any element left in left subarr or right subarr
    while (i<=mid) {
      temp[k++] = arr[i++];//first the k and i works as index and then after allocation 
    }//it increments
    while (j<=ei) {
      temp[k++] = arr[j++];
    }
    //copying the temp arry to original array
    for(k=0, i=si; i<=ei; i++, k++) {//i should go till ei as it changes every time.
      arr[i] = temp[k];//note the i should be si and not 0 as the subarr's si can be other than
    }//zero but the k should be zero as every time a new array is created .
  }
  public static void main(String[] args) {
    int arr[] = {6,3,9,5,2,8};
    mSort(arr, 0, arr.length-1);
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }
  }
}
