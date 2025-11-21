public class Trapping_rWater {

  public static void TrapWater(int arr[]) {
    int totalWater = 0;
    int maxLeft[] = new int[arr.length];// Auxiliary array
    maxLeft[0] = arr[0];
    for (int i = 1; i < arr.length; i++) {
      maxLeft[i] = Math.max(maxLeft[i - 1], arr[i]);
    }
    int maxRight[] = new int[arr.length];// Auxiliary array
    maxRight[arr.length - 1] = arr[arr.length - 1];
    for (int i = arr.length - 2; i >= 0; i--) {// edge case on i == 0;
      maxRight[i] = Math.max(arr[i], maxRight[i + 1]);
    }
    for (int i = 0; i < arr.length; i++) {
      int curr = (Math.min(maxLeft[i], maxRight[i])) - arr[i];// formula for current bar
      totalWater += curr;
    }
    System.out.println("Total water trapped is :" + totalWater);
  }

  public static int trap(int[] height) {// ( another approach ) no auxiliary arrays used; 
    int n = height.length;              // directly answer is found for that particular bar
    int res = 0, l = 0, r = n - 1;
    int rMax = height[r], lMax = height[l];
    while (l < r) {
      if (lMax < rMax) {// left side has minimum. so the left only matters
        l++;
        lMax = Math.max(lMax, height[l]);
        res += lMax - height[l];//cuz, starting index doesn't contain any water(for 1st iteration)
      } else {//right side has the minimum. so right side only matters
        r--;
        rMax = Math.max(rMax, height[r]);
        res += rMax - height[r];//cuz, ending index doesn't contain any water (for 1st iteration)
      }
      //calculate: res += maxHeightSoFar - currentHeight.
    }
    return res;
  }

  public static void main(String[] args) {
    int height[] = { 4, 2, 0, 6, 3, 2, 5 };
    System.out.println(trap(height));;
  }
}
