public class LinkedList {
  Node head;
  Node tail;
  int size;

  public void addFirst(int data) {
    Node newNode = new Node(data);
    if (head == null) {
      size = 1;
      head = tail = newNode;
      return;
    }
    newNode.next = head;
    head = newNode;
    size++;
  }

  public void addLast(int data) {
    Node newNode = new Node(data);
    if (head == null) {
      size = 1;
      head = tail = newNode;
      return;
    }
    tail.next = newNode;
    tail = newNode;
    size++;
  }

  public void addIdx(int idx, int data) {
    if (idx == 0) {
      addFirst(data);
      return;
    }
    int i = 0;
    Node temp = head;
    Node newNode = new Node(data);
    while (i < idx - 1) {
      temp = temp.next;
      i++;
    }
    newNode.next = temp.next;
    temp.next = newNode;
    size++;
  }

  public void printLL() {
    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + "->");
      temp = temp.next;
    }
    System.out.println("null");
  }

  public int removeFirst() {
    if (head == null) {
      System.out.println("LL is empty");
      return -1;
    }
    int val = head.data;
    head = head.next;
    size--;
    return val;
  }

  public int removeLast() {
    if (head == null) {
      System.out.println("LL is empty");
      return -1;
    }
    Node temp = head;
    int i = 0;
    while (i < size - 2) {
      temp = temp.next;
      i++;
    }
    int val = temp.next.data;
    temp.next = null;
    tail = temp;
    size--;
    return val;
  }
  public int itrSearch(int key) {
    if(head == null) {
      System.out.println("LL is empty");
      return -1;
    }
    Node temp = head;
    int idx = 0;
    while (temp != null) {
      if(temp.data == key) {
        return idx;
      }
      idx++;
      temp = temp.next;
    }
    return -1;
  }
  public int helper(Node head, int key) {
    if(head == null) {
      System.out.println("LL is empty");
      return -1;
    }
    if(head.data == key) {
      return 0;
    }
    int idx = helper(head.next, key);
    if(idx == -1) {
      return -1;
    }
    return idx + 1;
  }
  public int recSearch(int key) {
    return helper(head, key);
  }

  public void reverse() {
    Node curr = tail = head;
    Node prev = null;
    Node next;

    while (curr != null) {
      next = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;
    }
    head = prev;
  }
  
  public int deleteNthfromEnd(int n) {
    Node prev = head;
    int i = 1;
    while (i < size-n) {
      prev = prev.next;
      i++;
    }
    int val = prev.next.data;
    prev.next = prev.next.next;
    return val;
  }
  public Node findMid(Node head) {
    Node fast = head;
    Node slow = head;
    while (fast != null && fast.next != null) {//if its done like this (fast.next != null && fast != null) it would fail at some point as
      slow = slow.next;//                      fast.next would be null because of the second case fast != null, so put it in right way
      fast = fast.next.next;
    }
    return slow;
  }
  public boolean checkPalindrome() {
    if(head.next == null || head == null) {
      return true;
    }
    //find Mid
    Node midNode = findMid(head);
    //reverse ll from mid
    Node prev = null;
    Node curr = midNode;
    Node next;
    while (curr != null) {
      next = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;
    }
    Node right = prev;//right head
    Node left = head;//left head

    //check if two are same
    while (right != null) {
      if(right.data != left.data) {
        return false;
      }
      right = right.next;
      left = left.next;
    }
    return true;
  }
  public static void main(String[] args) {
    LinkedList ll = new LinkedList();
    // ll.addFirst(2);
    // ll.addFirst(1);
    // ll.addLast(3);
    // ll.addLast(4);
    // ll.addLast(5);
    // ll.printLL();
    // System.out.println(ll.size);
    // System.out.println(ll.removeFirst());
    // System.out.println(ll.removeLast());
    // ll.printLL();
    // System.out.println(ll.size);
    // System.out.println(ll.recSearch(3));
    // ll.reverse();
    // ll.printLL();
    // System.out.println(ll.head.data +"  " + ll.tail.data);
    // System.out.println(ll.deleteNthfromEnd(3));
    ll.addLast(1);
    ll.addLast(2);
    ll.addLast(1);
    ll.addLast(4);
    ll.printLL();
    System.out.println(ll.checkPalindrome());
  }
}