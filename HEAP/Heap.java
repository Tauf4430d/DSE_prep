import java.util.ArrayList;

class Heap {
  static ArrayList<Integer> arr = new ArrayList<>();

  public void add(int val) {
    //add the value at last
    arr.add(val);

    //fix heap
    int x = arr.size()-1;
    int parent = (x-1)/2; 

    while(arr.get(x) < arr.get(parent)) {
      int temp = arr.get(x);
      arr.set(x, arr.get(parent));
      arr.set(parent, temp);

      x = parent;
      parent = (x-1) / 2;
    }
  }
  public int peek() {
    return arr.get(0);
  }
  public boolean isEmpty() {
    return arr.size() == 0;
  }
  private void heapify(int i) {
    int leftChild = (2*i)+1;
    int rightChild = (2*i)+2;
    int minIdx = i;
    //first comparison with parent(i as minIdx) and then with the real minIdx on second if statement;
    if(leftChild < arr.size() && arr.get(minIdx) > arr.get(leftChild)) {
      minIdx = leftChild;
    }
    if(rightChild < arr.size() && arr.get(minIdx) > arr.get(rightChild)) {
      minIdx = rightChild;
    }
    if(minIdx != i) {
      int temp = arr.get(minIdx);
      arr.set(minIdx, arr.get(i));
      arr.set(i, temp);

      heapify(minIdx);
    }
  }
  public int remove() {
    //To return the removed value
    int data = arr.get(0);

    //swap 1st and last node
    int temp = arr.get(0);
    arr.set(0, arr.get(arr.size()-1));
    arr.set(arr.size()-1, temp);

    //remove last element
    arr.remove(arr.size()-1);

    //heapify
    heapify(0);
    System.out.println(arr);
    return data;
  }
  public static void main(String[] args) {
    Heap h = new Heap();
    h.add(5);
    h.add(4);
    h.add(3);
    h.add(2);

    h.remove();
    h.remove();
    h.remove();
  }
}