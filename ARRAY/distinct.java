import java.util.Arrays;
import java.util.HashSet;

public class distinct {//O(n^2)
  public static boolean bruteForce(int[] arr) {
    Arrays.sort(arr);
    for(int i=0;i<arr.length-1; i++) {
      for(int j=i+1; j<arr.length; j++){
        if(arr[i] == arr[j]) {
          return true;
        }
      }
    }
    return false;
  }
  public static boolean usingSets(int[] arr) {//O(n)
    HashSet<Integer> set = new HashSet<>();
    for(int i=0; i<arr.length;i++) {
      if(set.contains(arr[i])) {
        return true;
      }else{
        set.add(arr[i]);
      }
    }

    return false;
  }
  public static void main(String[] args) {
    int arr[] = {1, 2,3,4,5,6};
    System.out.println(usingSets(arr));
  }
}
