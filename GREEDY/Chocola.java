import java.util.Arrays;
import java.util.Collections;

public class Chocola {
  public static void main(String[] args) {
    int n = 4, m = 6;
    Integer verCost[] = {2, 1, 3, 1, 4};// m-1 
    Integer horCost[] = {4, 1, 2};// n -1

    Arrays.sort(verCost, Collections.reverseOrder());
    Arrays.sort(horCost, Collections.reverseOrder());

    int h = 0, v = 0; // pointer for the arrays
    int hp = 1, vp = 1; //A whole piece
    int cost = 0;

    while (h < horCost.length && v < verCost.length) {
      if(horCost[h] <= verCost[v]) {//vertical cut
        cost += (verCost[v] * hp); //vertical cut goes through all horizontal pieces
        v++;
        vp++;
      }else{
        cost += (horCost[h] * vp); //horizontal cut goes through all vertical pieces
        h++;
        hp++;
      }
    }
    //remaining shit on either array
    while (h < horCost.length) {
      cost += (horCost[h] * vp);
      h++; 
      hp++;
    }
    while (v < verCost.length) {
      cost += (verCost[v] * hp); 
      v++;
      vp++;
    }
    System.out.println(cost);
  }
}
