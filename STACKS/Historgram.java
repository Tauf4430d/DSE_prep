public class Historgram {
  private static int[] prevS(int arr[]) {
    int n = arr.length; 
    int s[] = new int[n];
    int res[] = new int[n];
    int top = -1;

    for(int i=0; i<n; i++) {
      while(top > -1 && arr[s[top]] >= arr[i]) {//'=' says that we  need to pop out that element which is equal to curr 
        top--;                                  // cuz we also including that 
      }
      if(top == -1) res[i] = -1;
      else res[i] = s[top];
      s[++top] = i;//storing index;
    }
    return res;
  }
  private static int[] nextS(int arr[]) {
    int n = arr.length; 
    int s[] = new int[n];
    int res[] = new int[n];
    int top = -1;

    for(int i=n-1; i>=0; i--) {
      while(top > -1 && arr[s[top]] >= arr[i]) {//'=' says that we  need to pop out that element which is equal to curr 
        top--;                                  // cuz we also including that 
      }
      if(top == -1) res[i] = n;
      else res[i] = s[top];
      s[++top] = i;//storing index;
    }
    return res;
  }
  public static int maxArea(int[] arr) {
    int n = arr.length, max = Integer.MIN_VALUE;
    int prev[] = prevS(arr);
    int next[] = nextS(arr);

    for(int i=0; i<n; i++) {
      int width = next[i] - prev[i] - 1;
      int curr = arr[i] * width;
      max = Math.max(max, curr);
    }
    return max;
  }
  public static void main(String[] args) {
    int arr[] = {1,1};
    System.out.println(maxArea(arr));
  }
}
