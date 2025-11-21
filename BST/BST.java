import java.util.ArrayList;

public class BST {
  static class Node {
    int data; 
    Node left;
    Node right;

    Node(int data) {
      this.data = data;
      left = null;
      right = null;
    }
  }
  public static Node insert(Node root, int val) {
    if(root == null) {
      return new Node(val);
    }
    if(root.data < val) {
      root.right = insert(root.right, val);
    } else {
      root.left = insert(root.left, val);
    }
    return root;
  }
  public static void inOrder(Node root) {
    if(root == null) {
      return;
    }
    inOrder(root.left);
    System.out.print(root.data + " ");
    inOrder(root.right);
  }
  public static void preOrder(Node root) {
    if(root == null) return;

    System.out.print(root.data + " ");
    preOrder(root.left);
    preOrder(root.right);
  }
  public static boolean search(Node root, int key) { //O(H) 
    if(root == null) {
      return false;
    }
    if(root.data == key) return true;
    if(root.data > key) {
      return search(root.left, key);
    }else {
      return search(root.right, key);
    }
  }
  public static Node findInorderSuccessor(Node root) {
    while (root.left != null) {
      root = root.left;
    }
    return root;
  }
  public static Node delete(Node root, int key) {
    if(root.data > key) {
      root.left = delete(root.left, key);
    }else if(root.data < key) {
      root.right = delete(root.right, key);
    }else {//found
      //case 1: No child
      if(root.left == null && root.right == null) {
        return null;
      }
      //case 2: Two child
      if(root.left == null) {//only right child
        return root.right;
      }
      if(root.right == null) {//only left child
        return root.left;
      }
      //case 3: Two child
      Node IS = findInorderSuccessor(root.right);
      root.data = IS.data; 
      root.right = delete(root.right, IS.data);
    }

    return root;
  }
  public static void printInRange(Node root, int s, int e) {
    if(root == null) return;
    if(root.data <= e && root.data >= s) {
      printInRange(root.left, s, e);
      System.out.print(root.data + " ");
      printInRange(root.right, s, e);
      return;
    }
    if(root.data > e) {
      printInRange(root.left, s, e);
    }else{
      printInRange(root.right, s, e);
    }
  }
  public static void rootToLeaf(Node root, ArrayList<Integer> arr) {
    if(root == null) return;
    arr.add(root.data);
    if(root.left == null && root.right == null) {
      System.out.println(arr); 
    } 
    if(root.left != null) rootToLeaf(root.left, arr);
    if(root.right != null) rootToLeaf(root.right, arr);
    arr.remove(arr.size()-1);
  }
  public static boolean IsValidBST(Node root, Node min, Node max) {
   if(root == null) {
    return true;
   } 
   if(min != null && root.data <= min.data) {
    return false;
   }
   if(max != null && root.data >= max.data) {
    return false;
   }
   return IsValidBST(root.left, min, root) && IsValidBST(root.right, root, max);
  }
  public static Node mirrorBST(Node root) {
    if(root == null) return null;
    
    Node mirroredLeftST = mirrorBST(root.left);
    Node mirroredRightST = mirrorBST(root.right);

    root.left = mirroredRightST;
    root.right = mirroredLeftST;

    return root;
  }
  public static Node sortedArrToBST(int arr[], int st, int end) {
    if(st > end) {
      return null;
    }
    int mid = (st+end) / 2;
    Node root = new Node(arr[mid]);
    root.left = sortedArrToBST(arr, st, mid-1);
    root.right = sortedArrToBST(arr, mid+1, end);
    return root;
  }
  static class Info {
    boolean isBST;
    int size;
    int max;
    int min;

    Info(boolean isBST, int size, int max, int min) {
      this.isBST = isBST;
      this.size = size;
      this.max = max;
      this.min = min;
    }
  }
  static int maxSize = 0;

  public static Info maxSizeBST(Node root) {
    if(root == null) {
      return new Info(true, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
    Info leftInfo = maxSizeBST(root.left);
    Info rightInfo = maxSizeBST(root.right);
    int size = leftInfo.size + rightInfo.size+ 1;
    int max = Math.max(root.data, Math.max(leftInfo.max, rightInfo.max));
    int min = Math.min(root.data, Math.min(leftInfo.min, rightInfo.min));

    if(root.data <= leftInfo.max || root.data >= rightInfo.min) {
      return new Info(false, size, max, min);
    }
    if(leftInfo.isBST && rightInfo.isBST) {
      maxSize = Math.max(maxSize, size);
      return new Info(true, size, max, min);
    }
    return new Info(false, size, max, min);
  }
  public static void main(String[] args) {
    // int arr[] = {5, 1, 3, 4, 7,23, 6, 56, 12, -2, -4};
    // Node root = null;
    // for (int i = 0; i < arr.length; i++) {
    //   root = insert(root, arr[i]);
    // }
    // inOrder(root);
    // System.out.println();
    // System.out.println(search(root, 7));
    // delete(root, 4);
    // System.out.println();
    // inOrder(root);
    // printInRange(root, 1, 10);
    // rootToLeaf(root, new ArrayList<Integer>());

    // System.out.println(IsValidBST(root, null, null));

    // Node root = new Node(8);
    // root.left = new Node(5);
    // root.right = new Node(10);
    // root.left.left = new Node(3);
    // root.left.right = new Node(6);
    // root.right.right = new Node(11);
    // Node mirrored = mirrorBST(root);
    // inOrder(mirrored);

    int[] arr = {3,5,6,8,10,11,12};
    Node root = sortedArrToBST(arr, 0, arr.length-1);
    preOrder(root);
  }
}