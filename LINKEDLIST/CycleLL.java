public class CycleLL {
  public static boolean isCycle(Node head) {
    Node fast = head;
    Node slow = head;

    while (fast != null  && fast.next != null) {
      slow = slow.next;//slow++;
      fast = fast.next.next;//fast+2;
      if(fast == slow) {
        return true;
      }
    }
    return false;
  }
  public static void removeCycle(Node head) {
    //first find is there a cycle
    Node fast = head;
    Node slow = head;
    boolean iscycle = false;
    while (fast != null  && fast.next != null) {
      slow = slow.next;//slow++;
      fast = fast.next.next;//fast+2;
      if(fast == slow) {
        iscycle = true;
        break;
      }
    }
    if(!iscycle) {
      return;
    }
    Node prev = fast;
    slow = head;
    while (fast != slow) {
      prev = fast;
      fast = fast.next;
      slow = slow.next;
    }
    prev.next = null;
  }
  public static void main(String[] args) {
    Node temp = new Node(1);
    temp.next = new Node(2);
    temp.next.next = new Node(3);
    temp.next.next.next = new Node(4);
    temp.next.next.next.next = temp.next;
    //1->2->3->4->2
    System.out.println(isCycle(temp));
    removeCycle(temp);
    System.out.println(isCycle(temp));
  }
}
