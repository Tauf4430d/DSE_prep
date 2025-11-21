import java.util.*;

public class Itinery {
  public static void it(List<String[]> tr) {
    HashMap<String, String> hm = new HashMap<>();
    for(String[] str : tr) {
      hm.put(str[0], str[1]);
    }
    String start= "";
    for(String s : hm.keySet()) {
      if(!hm.containsValue(s)) {
        start = s;
        break;
      }
    }
    System.out.print(start);
    start = hm.get(start);//it should run n+1 times, cuz n destinations and 1 starting point
    for(int i=0; i<hm.size(); i++) {
      System.out.print("->" + start);
      start = hm.get(start);
    }
  }
  public static void main(String[] args) {
    List<String[]> trips = new ArrayList<>();
    trips.add(new String[]{"Chennai", "Bengaluru"});
    trips.add(new String[]{"Mumbai", "Delhi"});
    trips.add(new String[]{"Goa", "Chennai"});
    trips.add(new String[]{"Delhi", "Goa"});

    it(trips);
  }
}