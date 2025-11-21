import java.util.*;
public class Kosaraju extends Graph{

  public static void createGraphLocal(ArrayList<Edge> graph[]) {
    for(int i=0; i<graph.length; i++) {
      graph[i] = new ArrayList<>();
    }
    graph[0].add(new Edge(0, 2, 0));
    graph[0].add(new Edge(0, 3, 0));

    graph[1].add(new Edge(1, 0, 0));

    graph[2].add(new Edge(2, 1, 0));

    graph[3].add(new Edge(3, 4, 0));
  }

  public static void topSort(ArrayList<Edge> graph[], int curr, boolean[] vis, Stack<Integer> s) {
    vis[curr] = true;

    for(int i=0; i<graph[curr].size(); i++) {
      Edge e = graph[curr].get(i);
      if(!vis[e.dest]) {
        topSort(graph, e.dest, vis, s);
      }
    }
    s.push(curr);
  }
  public static ArrayList<Edge>[] transpose(ArrayList<Edge> graph[]) {
    ArrayList<Edge> temp[] = new ArrayList[graph.length];

    //Grand fuck up, every index gets the same reference of the below created ArrayList
    // Arrays.fill(temp, new ArrayList<>());
    for(int i=0; i<graph.length; i++) {
      temp[i] = new ArrayList<>();
    }

    for(int i =0; i<graph.length; i++) {
      for(int j=0; j<graph[i].size(); j++) {
        Edge e = graph[i].get(j);
        //stored in graph[e.src] ==> e.src -> e.dest to store in temp[e.dest] ==> e.dest to e.src.
        temp[e.dest].add(new Edge(e.dest, e.src, 0));
      }
    }
    return temp;
  }

  public static void kosaraju(ArrayList<Edge> graph[]) {
    int n = graph.length;
    Stack<Integer> s = new Stack();
    boolean[] vis = new boolean[n];

    //step 1: normal dfs and store the topSort in the stack.
    for(int i = 0; i< n; i++) {
      if(!vis[i]) {
        topSort(graph, i, vis, s);
      }
    }

    //step 2: transpose the graph(toggle every edge's direction)
    ArrayList<Edge> trans[] = transpose(graph);

    //step 3: perform a normal dfs on the transpose graph
    Arrays.fill(vis, false);
    while(!s.isEmpty()) {
      int curr = s.pop();
      if(!vis[curr]) {
        System.out.print("SCC -> ");
        dfs(trans, curr, vis);
        System.out.println();
      }
    }
  }
  public static void main(String[] args) {
    int V = 5;

    ArrayList<Edge> graph[] = new ArrayList[V];
    createGraphLocal(graph);
    kosaraju(graph);
  }
}
