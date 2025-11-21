import java.util.HashMap;
import java.util.Map;

public class majority {
  public static int find(int[] arr) {
    HashMap<Integer, Integer> hm = new HashMap<>();
    for(int i : arr){
      hm.put(i, hm.getOrDefault(i, 0) + 1);
    }
    for(Integer m : hm.keySet()) {
      if(hm.get(m) > (arr.length/3)) return m;
    }
    return -1;
  }
  public static void main(String[] args) {
    int[] arr = {1, 3, 2, 5, 1, 3, 1, 5,4 ,4 ,4 ,4 ,4 };
    System.out.println(find(arr));
  }
}
