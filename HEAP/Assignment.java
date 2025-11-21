import java.util.Comparator;
import java.util.PriorityQueue;

public class Assignment {
  public static void main(String[] args) {
    //Minimum Operations to Halve Array Sum

    int arr[] = {1, 5, 8, 19};
    int sum = 0;
    PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
    for(int i=0; i<arr.length; i++) {
      sum += arr[i];
      pq.add(arr[i]);
    }
    int curr = sum, count = 0;
    while(pq.size() > 0 && curr > (sum/2)) {
      int now = pq.remove();
      curr -= now;
      curr += now/2;
      count++;
    }
    System.out.println(count);
    System.out.println(curr);
  }
}
