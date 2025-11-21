public class MergeSort {
  private static Node getMid(Node head) {
    Node slow = head;
    Node fast = head.next;

    while (fast != null) {
      slow = slow.next;
      fast = fast.next.next;
    }
    return slow;
  }
  private static Node merge(Node Rh, Node Lh) {
    Node MergedLL = new Node(-1);
    Node temp = MergedLL;
    while (Rh != null || Lh !=null) {
      if(Rh.data < Lh.data) {
        temp.next = Rh;
        Rh = Rh.next;
        temp = temp.next;
      }else {
        temp.next = Lh;
        Lh = Lh.next;
        temp = temp.next;
      }
    }
    while (Rh != null) {
      temp.next = Rh;
      Rh = Rh.next;
      temp = temp.next;
    }
    while (Lh != null) {
      temp.next = Lh;
      Lh = Lh.next;
      temp = temp.next;
    }
    return MergedLL.next;
  }
  public static Node mergeSort(Node head) {
    // find MidNode and that should be either first half's last or second half's first. this example chose the firstoption.
    Node Rh = head;
    Node mid = getMid(head);
    Node Lh = mid.next;
    mid.next = null;

    mergeSort(Rh);
    mergeSort(Lh);

    return merge(Rh, Lh);
  }
  public static void main(String[] args) {
    LinkedList ll = new LinkedList();
    ll.addFirst(1);
    ll.addFirst(2);
    ll.addFirst(3);
    ll.addFirst(4);
    ll.addFirst(5);

    ll.printLL();
    mergeSort(ll.head);
    ll.printLL();

  }
}
