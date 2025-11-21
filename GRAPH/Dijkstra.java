import java.util.ArrayList;
import java.util.PriorityQueue;

public class Dijkstra extends Graph {
  
  static class Pair implements Comparable<Pair>{
    int n;
    int path; 

    public Pair(int n, int path) {
      this.n = n;
      this.path = path;
    }

    @Override
    public int compareTo(Pair p) {
      return this.path - p.path;//smallest path comes first in the pq(min heap).
    }
  }

  public static void dijkstra(ArrayList<Edge> graph[], int src) {
    int[] dist = new int[graph.length];//dist[i]==> distance from src to i.
    for(int i=0; i<graph.length; i++) {
      if(i == src) continue; 
      dist[i] = Integer.MAX_VALUE;//initialise with infinity
    }

    PriorityQueue<Pair> pq = new PriorityQueue<>();
    pq.add(new Pair(src, 0));//Initialising the pq with 0th node.

    boolean[] vis = new boolean[graph.length];
    while (!pq.isEmpty()) {
      Pair curr = pq.remove();
      if(!vis[curr.n]) {
        vis[curr.n] = true;
        for(int i=0; i<graph[curr.n].size(); i++) {
          Edge e = graph[curr.n].get(i);
          int u = e.src;//or curr.n
          int v = e.dest;
          int wt = e.wt;

          //relaxation
          if(dist[u] + wt < dist[v]) {
            dist[v] = dist[u] + wt;
            pq.add(new Pair(v, dist[v]));
          }
        }
      }
    }

    for(int i=0; i<graph.length; i++) {
      System.out.println(dist[i] + " ");
    }

  } 

  public static void main(String[] args) {
    ArrayList<Edge> graph[] = new ArrayList[6];
    createDirectedGraph(graph);
    dijkstra(graph, 0);
  }
}