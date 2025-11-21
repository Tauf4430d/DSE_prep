import java.util.*;

public class Stack1 {
  // implementation of Queue using 2 stacks
  static class Queue {
    static java.util.Stack<Integer> s1;
    static java.util.Stack<Integer> s2;

    Queue() {
      s1 = new java.util.Stack<>();
      s2 = new java.util.Stack<>();
    }

    boolean isEmpty() {
      return s1.empty() && s2.empty();
    }

    void add(int data) {
      if (s1.empty()) {
        while (!s2.empty()) {
          s1.push(s2.pop());
        }
        s2.push(data);
        while (!s1.empty()) {
          s2.push(s1.pop());
        }
      } else {
        while (!s1.empty()) {
          s2.push(s1.pop());
        }
        s1.push(data);
        while (!s2.empty()) {
          s1.push(s2.pop());
        }
      }
    }

    int remove() {
      if (isEmpty()) {
        System.out.println("Queue is Empty");
        return -1;
      }
      int val;
      if (s1.empty()) {
        val = s2.pop();
      } else {
        val = s1.pop();
      }
      return val;
    }
  }

  // implementation of stack using two queues
  static class Stack {
    static java.util.Queue<Integer> q1 = new LinkedList<>();
    static java.util.Queue<Integer> q2 = new LinkedList<>();

    boolean empty() {
      return q1.isEmpty() && q2.isEmpty();
    }

    void push(int data) {
      if (!q1.isEmpty()) {
        q1.add(data);
      } else {
        q2.add(data);
      }
    }

    int pop() {
      if (empty()) {
        System.out.println("Stack is empty");
        return -1;
      }
      int top = -1;
      if (!q1.isEmpty()) {
        while (!q1.isEmpty()) {
          top = q1.remove();
          if(q1.isEmpty()) {
            break;
          }
          q2.add(top);
        }
      } else {
        while (!q2.isEmpty()) {
          top = q2.remove();
          if(q2.isEmpty()) {
            break;
          }
          q1.add(top);
        }
      }
      return top;
    }
    int peek() {
      if (empty()) {
        System.out.println("Stack is empty");
        return -1;
      }
      int top = -1;
      if (!q1.isEmpty()) {
        while (!q1.isEmpty()) {
          top = q1.remove();
          q2.add(top);
        }
      } else {
        while (!q2.isEmpty()) {
          top = q2.remove();
          q1.add(top);
        }
      }
      return top;
    }
  }
  public static void main(String[] args) {
    // Queue q = new Queue();
    // q.add(5);
    // q.add(6);
    // q.add(7);
    // while (!q.isEmpty()) {
    //   System.out.println(q.remove());
    // }
    // System.out.println(q.remove());
    Stack s = new Stack();
    s.push(4);
    s.push(5);
    s.push(6);
    System.out.println(s.pop());
    System.out.println(s.peek());
  }
}
