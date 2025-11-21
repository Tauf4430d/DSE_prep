import java.util.Arrays;

public class BellmanFord {
  public static int[] bellmanFord(int V, int[][] edges, int src) {
    int dis[] = new int[V];
    Arrays.fill(dis, Integer.MAX_VALUE);
    dis[src] = 0;

    //Running V times(0 to V-1 is V times), cuz we need one more iteration to
    //find the negative cycle
    for(int i=0; i < V; i++) {
      for(int[] e : edges) {
        int u = e[0];
        int v = e[1];
        int wt = e[2];

        if(dis[u] != Integer.MAX_VALUE && dis[u] + wt < dis[v]) {

          if(i == V-1) {
            return new int[]{-1};
          }

          dis[v] = dis[u] + wt;
        }
      }
    }
    return dis;
  }
  public static void main(String[] args) {
        
    // Number of vertices in the graph
    int V = 5;

    // Edge list representation: {source, destination, weight}
    //No negative cycle or cycle at all
    int[][] edges = new int[][] {
        {1, 3, 2},    
        {4, 3, -1},   
        {2, 4, 1},    
        {1, 2, 1},    
        {0, 1, 5}     
    };

    // Source vertex for Bellman-Ford algorithm
    int src = 0;

    // Run Bellman-Ford algorithm from the source vertex
    int[] ans = bellmanFord(V, edges, src);

    // Print shortest distances from the source to all vertices
    for (int dist : ans) 
        System.out.print(dist + " ");
  }
  
}
