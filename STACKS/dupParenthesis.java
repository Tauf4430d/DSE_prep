import java.util.Stack;

public class dupParenthesis {
  public static boolean check(String str) {
    Stack<Character> stack = new Stack<>();

    for (int i = 0; i < str.length(); i++) {
      char curr = str.charAt(i);

      // Push only when it's not a closing parenthesis
      if (curr == ')') {
        int count = 0;
        // Ensure stack is not empty and process till matching '('
        while (!stack.isEmpty() && stack.peek() != '(') {
          stack.pop();
          count++;
        }

        // If the stack is empty, it indicates unmatched parenthesis
        if (stack.isEmpty()) {
          return false; // Unbalanced parentheses
        }

        // Pop the opening parenthesis '('
        stack.pop();

        // If no characters or just one character between '(', ')', it's redundant
        if (count < 1) {
          return true;
        }
      } else {
        stack.push(curr);
      }
    }

    // If the stack is not empty after processing, it's unbalanced
    return !stack.isEmpty();
  }

  public static void main(String[] args) {
    String str = "a+b";
    System.out.println(check(str));
  }
}
