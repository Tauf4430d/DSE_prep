import java.util.ArrayList;
import java.util.HashMap;

public class subArrWSumK {

  // only for +ve numbers; TC--> O(n), SC --> O(1)
  public static ArrayList<Integer> subarraySum(int[] arr, int target) {
    ArrayList<Integer> res = new ArrayList<>();
    int left = 0, currSum = 0;

    for (int right = 0; right < arr.length; right++) {
      currSum += arr[right];

      if (currSum >= target) {
        while (currSum > target && left < right) {
          currSum -= arr[left++];
        }

        if (currSum == target) {
          res.add(left);
          res.add(right);
          return res;
        }
      }
    }
    return res;
  }

  // for -ve numbers; TC--> O(n), SC --> O(n)
  public static void subArraySumForNeg(int[] arr, int n, int target) {
     // cur_sum to keep track of cumulative sum till that
    // point
    int cur_sum = 0;
    int start = 0;
    int end = -1;
    HashMap<Integer, Integer> hashMap = new HashMap<>();

    for (int i = 0; i < n; i++) {
      cur_sum = cur_sum + arr[i];
      // check whether cur_sum - sum = 0, if 0 it
      // means the sub array is starting from index 0-
      // so stop
      if (cur_sum - target == 0) {
        start = 0;
        end = i;
        break;
      }
      // if hashMap already has the value, means we
      // already
      // have subarray with the sum - so stop
      if (hashMap.containsKey(cur_sum - target)) {
        start = hashMap.get(cur_sum - target) + 1;
        end = i;
        break;
      }
      // if value is not present then add to hashmap
      hashMap.put(cur_sum, i);
    }
    // if end is -1 : means we have reached end without
    // the sum
    if (end == -1) {
      System.out.println(
          "No subarray with given sum exists");
    } else {
      System.out.println("Sum found between indexes "
          + start + " to " + end);
    }
  }

  public static void main(String[] args) {
    int[] arr = { 15, 2, 4, 8, 9, 5, 10, 23 };
    int target = 23;
    ArrayList<Integer> res = subarraySum(arr, target);

    for (int ele : res)
      System.out.print(ele + " ");
  }
}
