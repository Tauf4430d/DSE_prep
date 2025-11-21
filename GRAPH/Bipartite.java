import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Bipartite extends Graph{
  public static boolean isBipartite(ArrayList<Edge> graph[]) {
    int[] col = new int[graph.length];
    Arrays.fill(col, -1);

    Queue<Integer> q = new LinkedList<>();
    
    q.add(0);
    col[0] = 0;

    while (!q.isEmpty()) {

      int curr = q.remove();

      for(int i=0; i<graph[curr].size(); i++) {
        Edge e = graph[curr].get(i);
        //Case 1 : where neighbour is already colored and it's same as curr's.
        if(col[e.dest] == col[curr]) {
          return false;
        } else if(col[e.dest] == -1) {//Case 3 : Not colored
          col[e.dest] = 1 - col[curr];
          q.add(e.dest);
        }
      }
    }
    return true;
  }
  public boolean bfs(int[][] g) {
    int n = g.length;
    int[] cols = new int[n];
    Queue<Integer> q = new LinkedList<>();

    q.add(0);
    cols[0] = 1;

    while(!q.isEmpty()) {
      int curr = q.remove();

      for(int i : g[curr]) {
        if(cols[i] == cols[curr]) return false;
        else if(cols[i] == 0) {
          cols[i] = -(cols[curr]);
          q.add(i);
        }
      }
    }
    return true;
  }
  public static void main(String[] args) {
    int V = 7;
    ArrayList<Edge> graph[] = new ArrayList[V];
    createGraph(graph);
    System.out.println(isBipartite(graph));
  }
}
