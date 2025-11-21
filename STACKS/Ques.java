import java.util.Stack;

public class Ques {
  static void pushAtB(int data, Stack<Integer> s) {
    if(s.empty()) {
      s.push(data);
      return;
    }
    int val = s.pop();
    pushAtB(data, s);
    s.push(val);
  }
  public static void main(String[] args) {
    Stack<Integer> s = new Stack<>();
    s.push(1);
    s.push(2);
    s.push(3);
    pushAtB(4, s);
    while (!s.empty()) {
      System.out.println(s.pop());
    }
  }
}
