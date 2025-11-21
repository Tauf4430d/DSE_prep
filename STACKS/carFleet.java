import java.util.Arrays;
import java.util.Comparator;

public class carFleet {
  public static int car(int tar, int[] pos, int[] sp) {
    int n = sp.length;
    int arr[][] = new int[n][2];
    for(int i=0; i<n; i++) {
        arr[i][0] = pos[i];
        arr[i][1] = sp[i];
    }
    Arrays.sort(arr, (a, b) -> a[0] - b[0]);//ascending order
    double[] s = new double[n];
    int top = -1;
    for(int i=n-1; i>=0; i--) {//right to left (further to closest to target)
        double time = (double)(tar - arr[i][0])/arr[i][1];
        while(top==-1 || s[top]<time) {
            s[++top] = time;
        }
    }
    return top+1;
}

  public static void main(String[] args) {
    int sp[] = { 2, 4, 1, 1, 3 };
    int pos[] = { 10, 8, 0, 5, 3 };
    System.out.println(car(12, pos, sp));
  }
}
