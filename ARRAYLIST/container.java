import java.util.*;
public class container {
  public static int water(ArrayList<Integer> arr) {
    int max = Integer.MIN_VALUE;

    for (int i = 0; i < arr.size(); i++) {
      for (int j = i+1; j < arr.size(); j++) {
        int w = j-i;
        int h = Math.min(arr.get(i), arr.get(j));
        int curr = w * h;
        max = Math.max(max, curr);
      }
    }
    return max;
  }
  public static int pointerContainsWater(ArrayList<Integer> arr) {
    int lp = 0, rp = arr.size()-1, max = Integer.MIN_VALUE;

    while (lp < rp) {
      int w = rp - lp;
      int h = Math.min(arr.get(lp), arr.get(rp));
      int curr = w * h;
      max = Math.max(max, curr);
      if(arr.get(lp) < arr.get(rp)) lp++;
      else rp--;
    }
    return max;
  }
  public static void main(String[] args) {
    ArrayList<Integer> list = new ArrayList<>();

    list.add(1);
    list.add(8);
    list.add(6);
    list.add(2);
    list.add(5);
    list.add(4);
    list.add(8);
    list.add(3);
    list.add(7);
    System.out.println(pointerContainsWater(list));
  }
}
