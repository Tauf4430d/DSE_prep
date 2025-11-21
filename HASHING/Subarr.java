import java.util.HashMap;
import java.util.Map;

public class Subarr {
  public static int set(int[] arr) {
    HashMap<Integer, Integer> hm = new HashMap<>();
    
    int max = Integer.MIN_VALUE;
    int sum = 0;
    for(int i=0; i<arr.length; i++) {
      sum += arr[i];//prefix sum is calculated on the go.brilliant:)
      if(!hm.containsKey(sum)) hm.put(sum, i);
      else {
        int curr = i - hm.get(sum);
        max = Math.max(max, curr);
      }
    }
    return max;
  }
  //subarray sum equal to k
  public static int subSumtoK(int[] arr, int k) {
    HashMap<Integer, Integer> hm = new HashMap<>();
    int ans = 0, sum = 0;
    hm.put(0, 1);//if the total arr sums to K. ex : [45] k =45, there will be no 0 in the hm if we  
    for(int i=0; i<arr.length; i++){//did this hm.containsKey(sum-k) --> it will give false but it is a valid arr. so we add 0, 1(sum(i), count)
      sum += arr[i];
      if(hm.containsKey(sum-k)) ans += hm.get(sum-k);
      hm.put(sum, hm.getOrDefault(sum, 0) + 1);
    }
    return ans;
  }
  //down is the same but less LOC version. Intelligent
  public static int func(int nums[],int k) {
    Map<Integer, Integer> map = new HashMap<>();
      map.put(0, 1); // for subarray starting at index 0
      int sum = 0, count = 0;

      for (int num : nums) {
          sum += num;
          count += map.getOrDefault(sum - k, 0);
          map.put(sum, map.getOrDefault(sum, 0) + 1);
      }
      return count;
  }
  public static void main(String[] args) {
    // int arr[] = {15, -2, 2, -8, 1, 7, 10};
    // System.out.println(set(arr));
    int arr[] = {10, 2, -2, -20, 10};
    System.out.println(func(arr, -10));
  }
}
