import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class UnConnected extends Graph{
  //In this class, we use DFS and BFS on a graph that has unconnected 
  //components on it

  //we make sure that every vertices on every components is taken care
  //by manually handling every single vertex if it isn't visited already.
  public static void dfs(ArrayList<Edge> graph[]) {
    boolean[] vis = new boolean[graph.length];

    for(int i=0; i<graph.length; i++) {
      if(!vis[i]) {
        dfsUtil(graph, i, vis);
      }
    }
  }

  //normal dfs, nothing has changed from the Graph class' dfs
  public static void dfsUtil(ArrayList<Edge> graph[], int curr, boolean[] vis) {
    //visit current vertex
    System.out.print(curr + " ");
    vis[curr] = true;

    //then make a visit to every neighbour of curr if they aren't already visited
    for(int i=0; i<graph[curr].size(); i++) {
      Edge e = graph[curr].get(i);
      if(!vis[e.dest]) {
        dfs(graph, e.dest, vis);
      }
    }
  }

  public static void bfs(ArrayList<Edge> graph[]) {
    boolean vis[] = new boolean[graph.length];

    for(int i=0; i<graph.length; i++) {
      if(!vis[i]) {
        bfsUtil(graph, i, vis);
      }
    }
  }

  //In our Graph class BFS, it handles the vis[], but now it is passed as 
  //parameter
  public static void bfsUtil(ArrayList<Edge> graph[], int src, boolean[] vis) {
    Queue<Integer> q = new LinkedList<>();

    //Making our src as 0.
    q.add(src);

    while (!q.isEmpty()) {
      int curr = q.remove();

      if(!vis[curr]) {
        System.out.print(curr + " ");
        vis[curr] = true;
        for(int i=0; i<graph[curr].size(); i++) {
          Edge e = graph[curr].get(i);
          q.add(e.dest);
        }
      }
    }
  }

  public static void main(String[] args) {
    int V = 7;
    ArrayList<Edge> graph[] = new ArrayList[V];
    createGraph(graph);
    bfs(graph);
  }
}
