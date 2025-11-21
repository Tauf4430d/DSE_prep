import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class HasCycle extends Graph {
  public static boolean hasCycleDFS(ArrayList<Edge> graph[]) {
    boolean[] vis = new boolean[graph.length];

    for (int i = 0; i < graph.length; i++) {
      if (!vis[i]) {
        return hasCycleDFSUtil(graph, vis, 0, -1);
      }
    }
    return false;
  }

  public static boolean hasCycleDFSUtil(ArrayList<Edge> graph[], boolean[] vis, int curr, int par) {
    vis[curr] = true;

    // Why this for loop???
    // cuz we're checking every neighbour of a vertex.
    for (int i = 0; i < graph[curr].size(); i++) {
      // e --> a neighbour of curr vertex.
      Edge e = graph[curr].get(i);
      int dest = e.dest;
      /*
       * if we do the case 3 checking like this
       * if(!vis[e.dest] && hasCycleUtil(graph, vis, e.dest, curr)) return true;
       * we would get a wrong answer. Why??
       * if we do the recursive call, it will make the node(neihbour) as visited even
       * though, it is not visited for current level
       * and the else if catches this as visited node(vis[e.dest] == true). and at
       * times the neighbour will not be a parent and
       * this falsely reports a "back edge" which means there is a cycle.
       * PRO TIP: When doing graph traversal,
       * write logic for visited and unvisited neighbors separately. It’s clean,
       * readable, and avoids weird bugs like this one.
       */

      // case 3: not visited, so visit and return what it returns;
      if (!vis[dest]) {
        if (hasCycleDFSUtil(graph, vis, dest, curr)) {
          return true;
        }
        // case 1 :Already visited, but parent ain't curr's.
      } else if (vis[dest] && dest != par) {
        return true;
      }
      // case 2: Already visited, but the it's curr's parent.
      // we didn't catch case 2 condition (vis[dest] && dest == par), cuz we're going
      // to ignore it anyway(bidirectional shit)
    }
    return false;
  }

  public static boolean hasCycleBFS(ArrayList<Edge> graph[]) {
     boolean[] vis = new boolean[graph.length];
    Queue<Edge> q = new LinkedList<>();

    q.add(new Edge(-1, 0, 0));
    vis[0] = true;

    while (!q.isEmpty()) {
      Edge e = q.remove();
      int src = e.src;
      int curr = e.dest;//0

      for(int i=0; i<graph[curr].size(); i++) {
        Edge n = graph[curr].get(i);
        if(!vis[n.dest]) {
          vis[n.dest] = true;
          q.add(n);
        //not visited and it is not bidirectional edge, meaning a back edge
        } else if(vis[n.dest] && n.dest != src) {
          return true;
        }
      }
    }
    return false;
  }

  public static boolean hasCycleDSU(int[][] edges, int V) {
    DisjointUnionSets dsu = new DisjointUnionSets(V);

    for(int i=0; i<edges.length; i++) {
      int x = edges[i][0];
      int y = edges[i][1];

      int parX = dsu.find(x);
      int parY = dsu.find(y);

      if(parX == parY) return true;

      dsu.union(parX, parY);
    }
    return false;

  }

  public static boolean isCycleDirected(ArrayList<Edge> graph[]) {
    boolean[] vis = new boolean[graph.length];
    // we use the "stack" as a recursive stack to track the path of the functions
    // if we go into a particular node, we mark it in the stack and when popping off
    // we mark it false.
    boolean[] stack = new boolean[graph.length];

    for (int i = 0; i < graph.length; i++) {
      if (!vis[i]) {
        if (isCycleDirUtil(graph, vis, stack, i))
          return true;
      }
    }
    return false;
  }

  public static boolean isCycleDirUtil(ArrayList<Edge> graph[], boolean[] vis, boolean[] stack, int curr) {
    vis[curr] = true;
    // to track the path of the ongoing DFS
    stack[curr] = true;

    for (int i = 0; i < graph[curr].size(); i++) {
      Edge e = graph[curr].get(i);
      if (stack[e.dest]) {
        return true;
      } else if (!vis[e.dest] && isCycleDirUtil(graph, vis, stack, e.dest))
        return true;
    }
    // to pop off this node from the ongoing DFS, as it is over.
    stack[curr] = false;

    return false;
  }

  public static void main(String[] args) {
    int V = 3;
    // ArrayList<Edge> graph[] = new ArrayList[V];
    // createGraph(graph);
    int[][] edges = {{0,1},{1,2},{0,2}};
    System.out.println(hasCycleDSU(edges, V));
  }
}
