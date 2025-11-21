public class rotatedSortArray {
  public static int search(int arr[], int target, int si, int ei) {
    if(si > ei) {
      return -1;
    }
    int mid = si + (ei-si) /2 ;

    if(arr[mid] == target) return mid;

    if(arr[si] <= arr[mid]){//mid on l1
      if(arr[si] <= target && target <= arr[mid]) {
        return search(arr, target, si, mid-1);//we didn't include mid because we already checked it .above
      }else {
        return search(arr, target, mid+1, ei);
      }
    }else{//mid on l2 // arr[si] > arr[mid] 
      if(arr[mid] <= target && target <= arr[ei]) {
        return search(arr, target, mid+1, ei);
      }else {
        return search(arr, target, si, mid-1);
      }
    }
  }
  public static void main(String[] args) {
    int arr[] = {4,5,6,0,1,2,3};
    System.out.println(search(arr, 0, 0, 6));
  }
}
