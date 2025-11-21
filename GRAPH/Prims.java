import java.util.*;

// Class to form pair
class Pair implements Comparable<Pair> {
  int v;
  int wt;

  Pair(int v, int wt) {
    this.v = v;
    this.wt = wt;
  }

  public int compareTo(Pair that) {
    return this.wt - that.wt;
  }
}

class Prims {

  // Function of spanning tree
  static int spanningTree(int V, int E, int edges[][]) {
    ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
    for (int i = 0; i < V; i++) {
      adj.add(new ArrayList<Pair>());
    }
    for (int i = 0; i < edges.length; i++) {
      int u = edges[i][0];
      int v = edges[i][1];
      int wt = edges[i][2];
      adj.get(u).add(new Pair(v, wt));// bidirectional
      adj.get(v).add(new Pair(u, wt));// that's why double addition of edge
    }
    // to keep the shortest wt vertex at front, so that we only choose greedly.
    PriorityQueue<Pair> pq = new PriorityQueue<Pair>();
    // starting from 0(or some where else)
    pq.add(new Pair(0, 0));
    // visited means it is in the MST set and not visited in non-MST set
    boolean[] vis = new boolean[V];
    int s = 0;
    while (!pq.isEmpty()) {
      Pair node = pq.poll();
      int v = node.v;
      int wt = node.wt;
      if (vis[v])
        continue;

      s += wt;
      vis[v] = true;
      for (Pair it : adj.get(v)) {
        // if it is not already visited, add it in the PQ
        // Meaning, were adding edges which connect from a vertex (v) which is recently
        // picked From PQ
        // to every neighbour of v which is in non-MST set.
        if (!vis[it.v]) {
          pq.add(new Pair(it.v, it.wt));
        }
      }
    }
    return s;
  }

  //prims on 2D graph, points are co-ordinates(x, y)
  public static int minCostConnectPoints(int[][] points) {
    int res = 0;
    int numVisited = 0;
    PriorityQueue<int[]> pq = new PriorityQueue<>(Collections.reverseOrder());
    int[] minDist = new int[points.length];
    Arrays.fill(minDist, Integer.MAX_VALUE);
    // Start with the first point
    pq.offer(new int[] { 0, 0 });
    while (numVisited < points.length) {
      int[] cur = pq.poll();
      // if already visited, continue;
      if (minDist[cur[0]] < 0) {
        continue;
      }
      // if not, visit
      minDist[cur[0]] = -1;
      // add the cost to the global
      res += cur[1];
      numVisited++;

      for (int i = 0; i < points.length; i++) {
        // if visited, continue
        if (minDist[i] < 0)
          continue;
        int d = dist(i, cur[0], points);
        if (d < minDist[i]) {
          pq.offer(new int[] { i, d });
          minDist[i] = d;
        }
      }
    }
    return res;
  }

  private static int dist(int i, int j, int[][] points) {
    return Math.abs(points[i][0] - points[j][0]) + Math.abs(points[i][1] - points[j][1]);
  }

  public static void main(String[] args) {
    // representation => edge list. (Counted only once)
    int graph[][] = new int[][] { { 0, 1, 4 }, { 0, 7, 8 }, { 1, 7, 11 }, { 2, 1, 8 }, { 3, 2, 7 }, { 2, 8, 2 },
        { 7, 8, 7 }, { 6, 7, 1 }, { 6, 8, 6 }, { 5, 6, 2 }, { 2, 5, 4 }, { 5, 4, 10 }, { 3, 5, 14 }, { 3, 4, 9 } };

    System.out.println(spanningTree(9, 14, graph));
  }
}