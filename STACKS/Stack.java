import java.util.ArrayList;
public class Stack {
  // ArrayList<Integer> s = new ArrayList<>();

  // boolean isEmpty() {
  //   return s.size() == 0;
  // }
  // void push(int data) {
  //   s.add(data);
  // }
  // int peek() {
  //   if(this.isEmpty()) {
  //     return -1;
  //   }
  //   return s.get(s.size()-1);
  // }
  // int pop() {
  //   if(this.isEmpty()) {
  //     return -1;
  //   }
  //   int val = s.get(s.size()-1);
  //   s.remove(s.size()-1);
  //   return val;
  // }
  class Node {
    int data;
    Node next;
    Node(int data) {
      this.data = data;
      this.next = null;
    }
  }
  Node head = null;
  boolean isEmpty() {
    return head == null;
  }
  void push(int data){
    Node temp = new Node(data);
    temp.next = head;
    head = temp;
  }
  int peek() {
    if(isEmpty()) {
      return -1;
    }
    return head.data;
  }
  int pop() {
    if(isEmpty()) return -1;
    int val = head.data;
    Node temp = head.next;
    head.next = null;
    head = temp;
    return val;
  }
  public static void main(String[] args) {
    Stack s = new Stack();
    s.push(1);
    s.push(2);
    s.push(3);
    while (!s.isEmpty()) {
      System.out.println(s.peek());
      s.pop();
    }
    System.out.println(s.peek());
    System.out.println(s.isEmpty());
  }
}