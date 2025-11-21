import java.util.Stack;

public class validParenthesis {
  public static boolean check(String str) {
    Stack<Character> stack = new Stack<>();

    for (int i = 0; i < str.length(); i++) {
      char curr = str.charAt(i);
      if (curr == '(' || curr == '[' || curr == '{') {
        stack.push(curr);
      } else {
        if (stack.isEmpty() ||
            (curr == '}' && stack.peek() != '{') ||
            (curr == ')' && stack.peek() != '(') ||
            (curr == ']' && stack.peek() != '[')) {
          return false;
        }
        stack.pop();
      }
    }
    if (stack.empty())
      return true;
    return false;
  }

  public static void main(String[] args) {
    String str = "}{{[()]}";
    System.out.println(check(str));
  }
}
