public class triplets {
  public static void func(int nums[]) {
    for(int i=0;i<nums.length-2;i++) {
      for(int j=i+2;j<nums.length;j++){
        if((nums[i]+nums[i+1]+nums[j]) == 0) {
          System.out.println("[ "+nums[i]+", "+nums[i+1]+", "+nums[j]+" ]");
        }
      }
    }
  }
  public static void main(String[] args) {
    int nums[] = {-1,0,1,2,-1,4};
    func(nums);
  }
}
