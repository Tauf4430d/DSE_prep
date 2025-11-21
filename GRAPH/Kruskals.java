import java.util.Arrays;
import java.util.Comparator;

public class Kruskals {
  public static int kruskalsMST(int V, int[][] edges) {

    //sorting based on wt
    Arrays.sort(edges, Comparator.comparingInt(e->e[2]));
    int count = 0, cost = 0;
    DisjointUnionSets dsu = new DisjointUnionSets(V);

    for(int i=0; count<V-1; i++) {
      int src = edges[i][0];
      int dest = edges[i][1];
      int wt = edges[i][2];

      //we can do union, cuz they're not in the same set yet
      if(dsu.find(src) != dsu.find(dest)) {
        dsu.union(src, dest);
        count++;
        cost += wt;
      }
    }
    return cost;
  }
  public static void main(String[] args) {

    // An edge contains, weight, source and destination
    int[][] edges = {
        { 0, 1, 10 }, { 1, 3, 15 }, { 2, 3, 4 }, { 2, 0, 6 }, { 0, 3, 5 }
    };

    System.out.println(kruskalsMST(4, edges));
  }
}
