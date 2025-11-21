import java.util.*;

public class Graph {
  static class Edge {
    int src;
    int dest;
    int wt;

    Edge (int src, int dest, int wt) {
      this.src = src;
      this.dest = dest;
      this.wt = wt;
    }
  }

  public static void createDirectedGraph(ArrayList<Edge> graph[]) {
    for(int i=0; i<graph.length; i++) {
      graph[i] = new ArrayList<>();
    }

    //Dijksta's example
    graph[0].add(new Edge(0, 1, 2));
    graph[0].add(new Edge(0, 2, 4));

    graph[1].add(new Edge(1, 3, 7));
    graph[1].add(new Edge(1, 2, 1));

    graph[2].add(new Edge(2, 4, 3));

    graph[3].add(new Edge(3, 5, 1));

    graph[4].add(new Edge(4, 3, 2));
    graph[4].add(new Edge(4, 5, 5));


    // graph[0].add(new Edge(0, 1, 0));
    // graph[0].add(new Edge(0, 2, 0));

    // graph[1].add(new Edge(1, 2, 0));

    // graph[2].add(new Edge(2, 3, 0));

    // graph[3].add(new Edge(3, 0, 0));

    // graph[0].add(new Edge(0, 3, 0));

    // graph[2].add(new Edge(2, 3, 0));

    // graph[3].add(new Edge(3, 1, 0));

    // graph[4].add(new Edge(4, 0, 0));

    // graph[5].add(new Edge(5, 0, 0));
    // graph[5].add(new Edge(5, 2, 0));

  }

  public static void createDirectedAcyclicGraph(ArrayList<Edge> graph[]) {
    for(int i=0; i<graph.length; i++) {
      graph[i] = new ArrayList<>();
    }

    graph[2].add(new Edge(2, 3, 0));

    graph[3].add(new Edge(3, 1, 0));

    graph[4].add(new Edge(4, 0, 0));
    graph[4].add(new Edge(4, 1, 0));

    graph[5].add(new Edge(5, 0, 0));
    graph[5].add(new Edge(5, 2, 0));

  }

  public static void createGraph(ArrayList<Edge> graph[]) {
    for(int i=0; i<graph.length; i++) {
      graph[i] = new ArrayList<>();
    }
    //this example is from the notes one (on BFS)

    // graph[0].add(new Edge(0, 1, 1));
    // graph[0].add(new Edge(0, 2, 1));

    // graph[1].add(new Edge(1, 0, 1));
    // graph[1].add(new Edge(1, 3, 1));

    // graph[2].add(new Edge(2, 0, 1));
    // graph[2].add(new Edge(2, 4, 1));

    // graph[3].add(new Edge(3, 1, 1));
    // graph[3].add(new Edge(3, 4, 1));
    // graph[3].add(new Edge(3, 5, 1));

    // graph[4].add(new Edge(4, 2, 1));
    // graph[4].add(new Edge(4, 3, 1));
    // graph[4].add(new Edge(4, 5, 1));

    // graph[5].add(new Edge(5, 3, 1));
    // graph[5].add(new Edge(5, 4, 1));
    // graph[5].add(new Edge(5, 6, 1));

    // graph[6].add(new Edge(6, 5, 1));

    graph[0].add(new Edge(0, 1, 0));
    graph[0].add(new Edge(0, 2, 0));

    graph[1].add(new Edge(1, 0, 0));
    // graph[1].add(new Edge(1, 2, 0));
    graph[1].add(new Edge(1, 3, 0));

    graph[2].add(new Edge(2, 0, 0));
    // graph[2].add(new Edge(2, 1, 0));
    graph[2].add(new Edge(2, 4, 0));

    graph[3].add(new Edge(3, 1, 0));
    // graph[3].add(new Edge(3, 4, 0));
    graph[3].add(new Edge(3, 5, 0));

    graph[4].add(new Edge(4, 2, 0));
    // graph[4].add(new Edge(4, 3, 0));
    graph[4].add(new Edge(4, 5, 0));

    graph[5].add(new Edge(5, 3, 0));
    graph[5].add(new Edge(5, 4, 0));
  }

  public static void allPaths(ArrayList<Edge> graph[], String path, int src, int dest) {
    if(dest == src) {
      System.out.println(path + " " + src);
      return;
    }
    path = path + " " + src;
    for(int i=0; i<graph[src].size(); i++) {
      Edge e = graph[src].get(i);
      allPaths(graph, path, e.dest, dest);
    }
  }

  public static void bfs(ArrayList<Edge> graph[]) {
    boolean vis[] = new boolean[graph.length];
    Queue<Integer> q = new LinkedList<>();

    //Making our src as 0.
    q.add(0);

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

  public static void dfs(ArrayList<Edge> graph[], int curr, boolean[] vis) {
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

  public static boolean hasPath(ArrayList<Edge> graph[], int src, int dest, boolean[] vis) {
    if(src == dest) return true;

    vis[src] = true;

    for(int i=0; i<graph[src].size(); i++) {
      Edge e = graph[src].get(i);
      if(!vis[e.dest] && hasPath(graph, e.dest, dest, vis)) {
        return true;
      }
    }
    return false;
  }

  public static void main(String[] args) {
    int V = 7;
    ArrayList<Edge> graph[] = new ArrayList[V];
    createGraph(graph);
    boolean[] vis = new boolean[V];
    dfs(graph, 1, vis);
    // System.out.println(hasPath(graph, 0,6, vis));
    // allPaths(graph, "", 0, 3);
  }
}