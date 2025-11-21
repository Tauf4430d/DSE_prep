import java.util.*;
public class pairSum {
  public static boolean pairSum1(ArrayList<Integer> arr, int n) {
    //there is obviously a brute force approach ---> making pairs

    int lp = 0, rp= arr.size()-1;
    while (lp<rp) {
      if(arr.get(lp)+arr.get(rp) == n) return true;
      else if(arr.get(lp)+arr.get(rp) < n) lp++;
      else rp--;
    }
    return false;
  }

  public static boolean pairSum2(ArrayList<Integer> arr, int n) {
    int bp=0;
    for(int i=0;i<arr.size(); i++) {
      if(arr.get(i) > arr.get(i+1)) {
        bp = i;
        break;
      }
    }
    int lp = bp+1, rp = bp;

    while (lp != rp) {
      if(arr.get(lp)+arr.get(rp) == n) return true;
      else if(arr.get(lp)+arr.get(rp) < n) lp=(lp+1)%arr.size();
      else rp=(rp+n-1)%arr.size();
    }
    return false;
  }

  public static void main(String[] args) {
    ArrayList<Integer> list = new ArrayList<>();

    list.add(5);
    list.add(6);
    list.add(1);
    list.add(2);
    list.add(3);
    list.add(4);
    System.out.println(pairSum2(list, 7));
  }
}
