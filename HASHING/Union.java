import java.util.HashSet;

public class Union {
  public static int Union(int arr[], int nums[]) {
    HashSet<Integer> hs = new HashSet<>();
    for(int i=0; i<arr.length; i++) {
      hs.add(arr[i]);
    }
    for(int i=0; i<nums.length; i++) {
      hs.add(nums[i]);
    }
    return hs.size();
  }
  public static int Intersection(int[] arr, int[] nums) {
    HashSet<Integer> hs = new HashSet<>();
    int count = 0;
    for(int i=0; i<arr.length; i++) {
      hs.add(arr[i]);
    }
    for(int i=0; i<nums.length; i++) {
      if(hs.remove(nums[i])) count++;
    }
    return count;
  }
  public static void main(String[] args) {
    int arr[] = {7, 3, 9};
    int nums[] = {6, 3, 9, 2, 9, 4};
    System.out.println(Union(arr, nums));
    System.out.println(Intersection(arr, nums));
  }
}
