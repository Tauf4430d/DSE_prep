class Queue { 
  //using arrays
  // static int[] arr;
  // static int rear;
  // static int size;

  // Queue(int n) {
  //   arr = new int[n];
  //   size = n;
  //   rear = -1;
  // }
  // boolean empty() {
  //   return rear == -1;
  // }
  // void add(int data) {
  //   if(rear == size-1) {
  //     System.out.println("Queue is Full");
  //     return;
  //   }
  //   rear++;
  //   arr[rear] = data;
  // }
  // int peek() {
  //   if(rear == -1) {
  //     System.out.println("Queue is Empty");
  //     return -1;
  //   }
  //   return arr[0];
  // }
  // int remove() {
  //   if(rear == -1) {
  //     System.out.println("Queue is Empty");
  //     return -1;
  //   }
  //   int val = arr[0];
  //   for (int i = 0; i < rear; i++) {
  //     arr[i] = arr[i+1];
  //   }
  //   rear--;
  //   return val;
  // }

  //using Arrays as Circular Queue

  // static int arr[];
  // static int size;
  // static int front;
  // static int rear;

  // Queue(int n) {
  //   arr = new int[n];
  //   size = n;
  //   front = rear = -1;
  // }
  // boolean empty() {
  //   return rear == -1 && front == -1;
  // }
  // boolean full() {
  //   return (rear+1)%size == front;
  // }
  // void add(int data) {
  //   if(full()) {
  //     System.out.println("Queue is Full");
  //     return;
  //   }
  //   if(front == -1) {
  //     front = 0;
  //   }
  //   rear = (rear+1)%size;
  //   arr[rear] = data;
  // }
  // int remove() {
  //   if(empty()) {
  //     System.out.println("Queue is Empty");
  //     return -1;
  //   }
  //   int val = arr[front];
  //   if(rear == front) {
  //     rear = front = -1;
  //   }else{
  //     front = (front+1)%size;
  //   }
  //   return val;
  // }
  // int peek() {
  //     if(empty()) {
  //       System.out.println("Queue is Empty");
  //       return -1;
  //     }
  //     return arr[front];
  //   }
  class Node {
    int data;
    Node next;

    Node(int data) {
      this.data = data;
      this.next = null;
    }
  }
  static Node head;
  static Node tail;

  Queue() {
    head = tail = null;
  }
  void add(int data) {
    Node newNode = new Node(data);
    if(head == null) {
      head = tail = newNode;
    }
    tail.next = newNode;
    tail = newNode;
  }
  boolean isEmpty() {
    return head == null;
  }
  int peek() {
    return head.data;
  }
  int remove() {
    if(head == null) {
      System.out.println("Queue is Empty");
      return -1;
    }
    int val = head.data;
    if(head == tail) {
      head = tail = null;
      return val;
    }
    head = head.next;
    return val;
  }
  public static void main(String[] args) {
    Queue q = new Queue();
    System.out.println(q.isEmpty());
    q.add(1);
    q.add(2);
    q.add(3);
    q.add(4);
    System.out.println(q.isEmpty());
    while (!q.isEmpty()) {
      System.out.println(q.peek());
      q.remove();
    }
  }
}