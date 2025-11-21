import java.util.*;
class Solution {

  public static int findMinArrowShots(int[][] points) {
      Arrays.sort(points, Comparator.comparingDouble(o -> o[0]));
      int arrow = points[0][1];
      int count = 1;
      for(int i=1; i<points.length; i++) {
          if(arrow < points[i][0] ) {
              arrow = points[i][1];
              count++;
          }
      }
      return count;
  }
  public static int maximumUnits(int[][] boxTypes, int truckSize) {
    Arrays.sort(boxTypes, Comparator.comparingDouble(o -> o[1]));
    int max = 0;
    for(int i=boxTypes.length-1; i >= 0; i--) {
        if(boxTypes[i][0] <= truckSize){
            max += boxTypes[i][0] * boxTypes[i][1];
            truckSize -= boxTypes[i][0];
        }else {
            max += boxTypes[i][1] * truckSize;
            truckSize = 0;
        }
    }
    return max;
}
  public static void main(String[] args) {
    // int points[][] = {{10,16},{2,8},{1,6},{7,12}};
    // System.out.println(findMinArrowShots(points));;
    int boxTypes[][] = {{1,3}, {2,2}, {3,1}};
    System.out.println(maximumUnits(boxTypes, 4));
  }
}