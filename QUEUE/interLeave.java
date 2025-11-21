import java.util.LinkedList;

public class interLeave {
  public static void check(java.util.Queue<Integer> q) {
    java.util.Queue<Integer> nQ = new LinkedList<>();
    int nSize = q.size()/2;//i made a mistake the mistake was in loop condition
    for (int i = 0; i < nSize; i++) {// i< (q.size()/2) as it changes every time 
      nQ.add(q.remove());//         cause i'm removing an element every time
    }
    while (!nQ.isEmpty()) {
      q.add(nQ.remove());
      q.add(q.remove());
    }
  }
  public static void main(String[] args) {
    java.util.Queue<Integer> q = new LinkedList<>();
    for(int i=1; i<11; i++) {
      q.add(i);
    }
    // System.out.println(q.size());
    check(q);
    while (!q.isEmpty()) {
      System.out.println(q.remove());
    }
  }

}
