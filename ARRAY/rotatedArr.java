public class rotatedArr {
  public static int search(int[] nums, int target) {// min will have index of minimum element of nums
    int min = minSearch(nums); 
    // find in sorted right
    if (nums[min] <= target && target <= nums[nums.length - 1]) {
      return bsearch(nums, min, nums.length - 1, target);
    } // find in sorted left
    else {
      return bsearch(nums, 0, min-1, target);
    }
  }

  // binary search to find the target in left to right boundary
  public static int bsearch(int nums[], int left, int right, int target) {
    while (left <= right) {
      int mid = left + (right - left) / 2;
      if (nums[mid] == target) {
        return mid;
      } else if (nums[mid] > target) {
        right = mid - 1;
      } else {
        left = mid + 1;
      }
    }
    return -1;
  }

  // smallest element index
  public static int minSearch(int nums[]) {
    int left = 0;
    int right = nums.length - 1;

    while (left < right) {
      int mid = left + (right - left) / 2;
      if (mid > 0 && nums[mid - 1] > nums[mid]) {
        return mid;
      } else if (nums[left] <= nums[mid] && nums[mid] > nums[right]) {//till in max subarry
        left = mid + 1;//the '=' above indicates that the left side is sorted. and min lies after the mid
      } else {//mid is between the left max array and left min array.
        right = mid - 1;//nums[left] > nums[mid] && nums[mid] <= nums[right]
      }
    }
    return left;
  }

  public static void main(String[] args) {
    int arr[] = { 4, 5, 6, 7, 0, 1, 2, 3 };
    System.out.println(search(arr, 0));
  }
}
