import java.util.*;

public class TopologicalSort extends Graph{
  public static void topSort(ArrayList<Edge> graph[]) {
    //Using DFS
    boolean[] vis = new boolean[graph.length];
    Stack<Integer> s = new Stack<>();

    for(int i=0; i<graph.length; i++) {
      if(!vis[i]) {
        topSortUtil(graph, vis, s, i);
      }
    }
    while (!s.isEmpty()) {
      System.out.print(s.pop() + " ");
    }
  }

  public static void topSortUtil(ArrayList<Edge> graph[], boolean[] vis, Stack<Integer> s, int curr) {
    vis[curr] = true;

    for(int i=0; i<graph[curr].size(); i++) {
      Edge e = graph[curr].get(i);
      if(!vis[e.dest]) {
        topSortUtil(graph, vis, s, e.dest);
      }
    }
    s.push(curr);
  }

  public static void calInDeg(ArrayList<Edge> graph[], int[] indeg) {
    for(int i=0; i<graph.length; i++) {
      for(int j=0; j<graph[i].size(); j++) {
        Edge e = graph[i].get(j);
        indeg[e.dest]++;
        //Why "indeg[e.dest]++"???
        //cuz we're calculating "in degree", which means no of incoming edges for a vertex
        // and that can be calculated by going on every edge and finding out it's destination.
      }
    }
  }

  public static void topSortBFS(ArrayList<Edge> graph[]) {
    int[] indeg = new int[graph.length];
    calInDeg(graph, indeg);
    Queue<Integer> q = new LinkedList<>();

    for(int i=0; i<graph.length; i++) {
      if(indeg[i] == 0) {
        q.add(i);
      }
    }

    //we remove and print whatever is in the queue, and simultaneously add the neighbours of
    //the removed vertices, when they hit 0 on their indeg.
    while (!q.isEmpty()) {
      int curr = q.remove();
      System.out.print(curr + " ");

      for(int i=0; i<graph[curr].size(); i++) {
        Edge e = graph[curr].get(i);
        indeg[e.dest]--;
        if(indeg[e.dest] == 0) q.add(e.dest);
      }
    }
  }

  public static void main(String[] args) {
    int V = 6;
    ArrayList<Edge> graph[] = new ArrayList[V];
    createDirectedAcyclicGraph(graph);
    topSortBFS(graph); 
  }
}
