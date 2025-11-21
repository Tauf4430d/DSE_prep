import java.util.Arrays;
import java.util.Comparator;

public class fractionalKnapsack {
  public static void main(String[] args) {
    int val[] = {60, 100, 120};
    int weight[]  = {10, 20, 30};
    int W = 50, value = 0;
    double ratio[][] = new double[val.length][2];// 0 => idx 1 => ratio(val/weight)
    for (int i = 0; i < val.length; i++) {
      ratio[i][0] = i;
      ratio[i][1] = (val[i]/weight[i]);
    }

    Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

    for (int i = ratio.length-1; i >= 0; i--) {
      int idx = (int)ratio[i][0];
      if(weight[idx] <= W) {
        value += val[idx];
        W -= weight[idx];
      }else{
        value += (W * ratio[i][1]);//made a mistake instead of ratio[i][1] i put ratio[idx][1] , which is fucking wrong.
        W = 0; 
        break;
      }
    }
    System.out.println(value);
  }
}
