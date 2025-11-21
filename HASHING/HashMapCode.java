import java.util.*;

public class HashMapCode {

  static class HashMap<K, V> {
    private class Node {
      K key;
      V value;

      public Node(K key, V value) {
        this.key = key;
        this.value = value;
      }
    }

    private int n;
    private int N;
    private LinkedList<Node> buckets[];

    @SuppressWarnings("unchecked")
    public HashMap() {
      this.N = 4;
      this.n = 0;
      this.buckets = new LinkedList[4];
      for (int i = 0; i < buckets.length; i++) {
        buckets[i] = new LinkedList<>();
      }
    }

    private int bucketIndex(K key) {
      return Math.abs(key.hashCode()) % N;
    }

    private int dataIndex(K key, int bi) {
      LinkedList<Node> ll = buckets[bi];
      int di = 0;
      for (int i = 0; i < ll.size(); i++) {
        if(key == ll.get(i).key){
          return di;
        }
        di++;
      }
      return -1;
    }
    private void rehash() {
      LinkedList<Node>[] oldBuc = buckets;
      buckets = new LinkedList[2*N];
      for(int i=0; i<buckets.length; i++) {
        buckets[i] = new LinkedList<>();
      }
      for(int i=0; i<oldBuc.length; i++) {
        LinkedList<Node> ll = oldBuc[i];
        for(Node n: ll) {
          put(n.key, n.value);
        }
      }
    }
    public boolean containsKey(K key) {
      int bi = bucketIndex(key);
      int di = dataIndex(key, bi);
      if(di != -1) {
        return true;
      }
      return false;
    }
    public V get(K key) {
      int bi = bucketIndex(key);
      int di = dataIndex(key, bi);
      if(di != -1) {
        return buckets[bi].get(di).value;
      }
      return null;
    }
    public V remove(K key) {
      int bi = bucketIndex(key);
      int di = dataIndex(key, bi);
      if(di != -1) {
        Node node = buckets[bi].remove(di);
        n--;
        return node.value;
      }
      return null;
    }
    public void put(K key, V value) {
      int bi = bucketIndex(key);
      int di = dataIndex(key, bi);
      if(di != -1) {
        Node node = buckets[bi].get(di);
        node.value = value;
      }else {
        Node node = new Node(key, value);
        buckets[bi].add(node);
        n++;
      }
      double lamda = (double)(n/N); 
      if(lamda > 2.0) {
        rehash();
      }
    }
    public ArrayList<K> keySet() {
      ArrayList<K> arr = new ArrayList<>();
      for(int i=0; i<buckets.length; i++) {
        for(Node node : buckets[i]) {
          arr.add(node.key);
        }
      }
      return arr;
    }
    public boolean isEmpty(){
      return n == 0;
    }
  }
  public static void main(String[] args) {
    HashMap<String, Integer> hm = new HashMap<>();
    hm.put("India", 150);
    hm.put("China", 120);
    hm.put("US", 50);
    hm.put("pak", 20);
    System.out.println(hm.containsKey("null"));
    System.out.println(hm.keySet());
    System.out.println(hm.get("India"));
    System.out.println(hm.remove("India"));
    System.out.println(hm.keySet());
  }

}
