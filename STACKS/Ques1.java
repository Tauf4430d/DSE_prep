import java.util.Stack;

public class Ques1 {
  public static void stockSpan(int prices[], int span[]) {
    Stack<Integer> s = new Stack<>();
    span[0] = 1;
    s.push(0);
    for (int i = 1; i < span.length; i++) {
      while (!s.empty() && prices[i] > prices[s.peek()]) {//Question's condition to track prev high
        s.pop();
      }
      if(s.empty()) {//if there no other prev high left which this conditions means, there are i elements that are consecutively less todays price
        span[i] = i+1;
      }else {//if not , curr index - prehigh index
        span[i] = i - s.peek();
      }
      s.push(i);
    }
  }
  public static void nextGreater(int arr[], int res[]) {
    Stack<Integer> s = new Stack<>();

    for (int i = arr.length-1; i >= 0; i--) {

      while (!s.empty() && arr[i] >= arr[s.peek()]) {
        s.pop();
      }
      if(s.empty()) res[i] = -1;
      else{
        res[i] = arr[s.peek()];//we return the next greater element;
      }
      s.push(i);//we store index and not element itself
    }
  }
  public static void dailyTemp(int arr[], int res[]) {
    Stack<Integer> s = new Stack<>();

    for (int i = arr.length-1; i >= 0; i--) {

      while (!s.empty() && arr[i] >= arr[s.peek()]) {
        s.pop();
      }
      if(s.empty()) res[i] = 0;
      else{
        res[i] = s.peek()-i;//we return distance between curr and next greater temp
      }
      s.push(i);//we store index and not element itself
    }
  //   powerful variant and textbook stuff (left  --> right )
  //   public static int[] dailyTemperatures(int[] temperatures) {
  //     int n=temperatures.length;
  //     int[] res = new int[n];
  //     int[] days = new int[n];
  //     int top = -1;
  //     for(int i=0; i<n; i++){
  //         while(top>-1 && temperatures[i]>temperatures[days[top]]){
  //             int prev = days[top--];
  //             res[prev] = i-prev;
  //         }
  //         days[++top] = i;
  //     }
  //     return res;
  // }
  }
  public static void main(String[] args) {
    int prices[] = {100,80,60,70,60,85,100};
    int span[] = new int[prices.length];
    stockSpan(prices, span);
    for (int i = 0; i < span.length; i++) {
      System.out.print(span[i] + " ");
    }
    // int arr[] = {6,8,0,1,3};
    // int res[] = new int[arr.length];
    // nextGreater(arr, res);
    // for (int i = 0; i < res.length; i++) {
    //     System.out.print(res[i] + " ");
    // }
    // System.out.println();
  }
}
