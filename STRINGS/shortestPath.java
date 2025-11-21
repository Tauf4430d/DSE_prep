public class shortestPath {
  public static double getShortestPath(String route) {
    int x = 0, y = 0;

    for (int i = 0; i < route.length(); i++) {
      switch (route.charAt(i)) {
        case 'N':
          y++;
          break;
        case 'S':
          y--;
          break;
        case 'E':
          x++;
          break;
        case 'W':
          x--;
          break;
      }
    }
    return (Math.sqrt(x^2 + y^2));
  }
  public static void main(String[] args) {
    String route = "NSNSNSNE ";
    System.out.println(getShortestPath(route));
  }
}
