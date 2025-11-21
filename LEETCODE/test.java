public class test {
  public static int arrayPairSum(int[] nums) {
    if (nums.length == 0) return 0; // Handle empty array

    int maxest = 0;
    System.out.println("Initial: " + maxest);
    int flag = 0;

    // Find the range of values in nums
    int max = Integer.MIN_VALUE;
    int min = Integer.MAX_VALUE;
    for (int num : nums) {
        max = Math.max(max, num);
        min = Math.min(min, num);
    }

    // Adjust for negative numbers
    int offset = min < 0 ? -min : 0; // Offset to handle negatives
    int[] count = new int[max + offset + 1];

    // Count occurrences of each number
    for (int num : nums) {
        count[num + offset]++;
    }

    // Process the count array
    for (int i = 0; i < count.length; i++) {
        while (count[i] > 0) {
            if (flag == 0) {
                maxest += i - offset; // Adjust back using the offset
            }
            flag = 1 - flag; // Toggle flag
            count[i]--;
        }
    }

    System.out.println("The maxest is " + maxest);
    return maxest;
}

public static int minSubArrayLen(int target, int[] nums) {
  int[] pSum = new int[nums.length];
  pSum[0] = nums[0];
  for(int i=1; i<nums.length; i++) {
      pSum[i] = pSum[i-1] + nums[i];
  }
  int minimal = Integer.MAX_VALUE;
  for(int i=0; i<nums.length; i++) {
      for(int j=i; j<nums.length; j++) {
          int currSum = (i == 0) ? pSum[j] : pSum[j] - pSum[i-1];
          if(currSum >= target && (j-i)+1 < minimal) {
              minimal = (j-i)+1;
          }  
      }
  }
  return minimal;
}
  public static void main(String[] args) {
    int arr[] = {2,3,1,2,4,3};
    System.out.println(minSubArrayLen(7, arr));
  }
}