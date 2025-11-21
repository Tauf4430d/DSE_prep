import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import javax.swing.tree.TreeNode;

public class BinaryTreeB {
  static class Node {
    int data;
    Node left;
    Node right;

    Node (int data) {
      this.data = data;
      this.left = null;
      this.right = null;
    }
  }
  // static class Info {
  //   int dia;
  //   int height; 

  //   Info(int d, int h) {
  //     this.dia = d;
  //     this.height = h;
  //   }
  // }
  static class Info {
    Node root;
    int hd;
    Info(Node r, int hd) {
      this.hd = hd;
      this.root = r;
    }
  }
  static class BinaryTree {
    static int idx = -1;

    Node buildTree(int nodes[]) {
      idx++;
      if(nodes[idx] == -1) {
        return null;
      }
      Node newNode = new Node(nodes[idx]);
      newNode.left = buildTree(nodes);
      newNode.right = buildTree(nodes);
      
      return newNode;
    } 
    void preOrderTraversal(Node root) {
      if(root == null) {
        return;
      }
      System.out.print(root.data + "  ");
      preOrderTraversal(root.left);
      preOrderTraversal(root.right);
    }
    void inOrderTraversal(Node root) {
      if(root == null) {
        return;
      }
      inOrderTraversal(root.left);
      System.out.print(root.data + "  ");
      inOrderTraversal(root.right);
    }
    void postOrderTraversal(Node root) {
      if(root == null) {
        return;
      }
      postOrderTraversal(root.left);
      postOrderTraversal(root.right);
      System.out.print(root.data + "  ");
    }
    void levelOrderTraversal(Node root) {
      if (root == null) {
        return;
      }
      Queue<Node> q = new LinkedList<>();
      q.add(root);
      q.add(null);

      while (!q.isEmpty()) {
        Node curr = q.remove();
        if (curr == null) {
          System.out.println();
          if (q.isEmpty()) break;
          else q.add(null);
        } else {
          System.out.print(curr.data + " ");
          if (curr.left != null) q.add(curr.left);
          if (curr.right != null) q.add(curr.right);
        }
      }
    }
    int height(Node root) {
      if(root == null) {
        return 0;
      }
      int lh = height(root.left);
      int rh = height(root.right);
      return Math.max(lh, rh)+1;
    }
    int count(Node root) {
      if(root == null) {
        return 0;
      }
      int lc = count(root.left);
      int rc = count(root.right);
      return lc + rc + 1;
    }
    int sum(Node root) {
      if(root == null) {
        return 0;
      }
      int ls = sum(root.left);
      int rs = sum(root.right);

      return ls + rs + root.data;  
    }
    int diameter(Node root) {
      if(root == null) {
        return 0;
      }
      int lh = height(root.left);
      int rh = height(root.right);
      int lDia = diameter(root.left);
      int rDia = diameter(root.right);

      return Math.max(lDia, Math.max(rDia, lh+rh+1));
    }
    // Info diameter2(Node root) {
    //   if(root == null) {
    //     return new Info(0, 0);
    //   }

    //   Info lInfo = diameter2(root.left);
    //   Info rInfo = diameter2(root.right);

    //   return new Info(Math.max(rInfo.dia, Math.max(lInfo.dia, lInfo.height+rInfo.height+1)), Math.max(rInfo.height, lInfo.height)+1);
    // }
    boolean isIdentical(Node root, Node subRoot) {
      if(root == null && subRoot == null) return true;
      else if(root == null || subRoot == null || subRoot.data != root.data) return false;
      if(!isIdentical(root.left, subRoot.left)) return false;
      if (!isIdentical(root.right, subRoot.right)) {
        return false;
      }
      return true;
    }
    boolean subTree(Node subRoot, Node root) {
      if(root == null) return false;
      if(subRoot.data == root.data) {
        if(isIdentical(root, subRoot)) return true;
      }
      return subTree(subRoot, root.left) || subTree(subRoot, root.right);
    }
    void kthLevel(Node root, int lvl, int k) {
      if(root == null) return;
      if(lvl == k) {
        System.out.print(root.data + " ");
        return;
      }
      kthLevel(root.left, lvl+1, k);
      kthLevel(root.right, lvl+1, k);
    }
    public int LCA(Node root, int n1, int n2) {
      ArrayList<Integer> l1 = new ArrayList<>();
      ArrayList<Integer> l2 = new ArrayList<>();

      if(!(getPath(root, n2, l2) && getPath(root, n1, l1))) {
        System.out.println("The given number is unreachable");
        return -1;
      }

      int i = 0;
      for(;i<l1.size() && i< l2.size(); i++) {//new syntax on for loop
        if(l1.get(i) != l2.get(i)){
          break;
        }
      }
      return l1.get(i-1);
    }
    public boolean getPath(Node root, int n, ArrayList<Integer> l) {
      if(root == null) return false;

      l.add(root.data);

      if(root.data == n) return true;

      if(getPath(root.left, n, l) || getPath(root.right, n, l)) return true;

      l.remove(l.size()-1);//backtracking the wrong ones

      return false;
    }
    public Node lca(Node root, int n1, int n2) {
      if(root == null || root.data == n1 || root.data == n2) return root;
      Node leftLca = lca(root.left, n1, n2);
      Node rightLca = lca(root.right, n1, n2);

      //where only leftLca has a value, i.e root have nothing to do with lca of those numbers cuz there is not a number from rightsub tree.
      if(rightLca == null) return leftLca;
      if(leftLca == null) return rightLca; //viceversa

      //if both have a value it means the root has a number on its left and right . and it is the lca
      return root;
    }
    public int lcaDist(Node root, int n) {
      if(root == null) return -1;
      if(root.data == n) return 0;
      int lcaleft = lcaDist(root.left, n);
      int lcaright = lcaDist(root.right, n);
      if(lcaleft == -1 && lcaright == -1) return -1;
      else if (lcaleft == -1 ) return lcaright+1;
      else return lcaleft+1;
    }
    public int minDist(Node root, int n1, int n2) {
      Node lca = lca(root, n1, n2);

      return lcaDist(lca, n1) + lcaDist(lca, n2);
    }
    public int kthAncestor(Node root, int n, int k) {
      if(root == null) return -1;
      if(root.data == n) return 0;

      int left = kthAncestor(root.left, n, k);
      int right = kthAncestor(root.right, n, k);

      if(left == -1 && right == -1) return -1;
      if (left == -1) {
        if(right + 1 == k) System.out.println(root.data);
      }else {
        if(left + 1 == k) System.out.println(root.data);
      }
      return Math.max(left+1, right+1);
    }
    public int sumTree(Node root) {
      if(root == null) return 0;
      int orgLeft = sumTree(root.left) ;//original value of that node
      int orgRight = sumTree(root.right);//original value of that node 
      int rdata = root.data;
      int newLeft = root.left == null ? 0 : root.left.data;//sum of every node that resides in the left node onto replace the left node's orgval
      int newRight = root.right == null ? 0 : root.right.data;
      root.data = orgLeft+orgRight+newLeft+newRight;
      return rdata;
    }
    public List<List<Integer>> zigzagLevelOrder(Node root) {
        if(root == null) return new ArrayList<>();
        Queue<Node> q = new LinkedList<>();
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> a = new ArrayList<>();
        int flag = 1;
        q.add(root);
        q.add(null);

        while(!q.isEmpty()) {
            Node curr = q.remove();
            if(curr == null) {
                if(flag == 1) {
                    Collections.reverse(a);
                    ans.add(a);
                    flag = 0;
                }else{
                    ans.add(a);
                }
                a = new ArrayList<>();
                if(q.isEmpty()) break;
                else q.add(null);
            }else {
                a.add(curr.data);
                q.add(curr.left);
                q.add(curr.right);
            }
        }
    return ans; 
    }
    public Node removeLeafNodes(Node root, int target) {
      if(root == null) return null;
      
      Node left = removeLeafNodes(root.left, target);
      Node right = removeLeafNodes(root.right,    target);

      if(left == null && right == null && root.data == target) {
          root = null;
          return null;
      }
      return root;
  }
  }
  public static void main(String[] args) {
    // int nodes[] = {1 ,2 , 4, -1, -1, 5, -1, -1, 3, 6 , -1, -1, 7, -1, -1};
    int nodes[] = {1, 2, 2, -1, -1, -1, 3, 2, -1, -1, 4, -1, -1};
    // int nos[] = {2, 4, -1, -1, 5, -1, -1};
    // BinaryTree btt = new BinaryTree();
    // Node rt = btt.buildTree(nos);
    BinaryTree bt = new BinaryTree();
    // BinaryTree.idx = -1;
    Node root = bt.buildTree(nodes);
    // bt.preOrderTraversal(root);
    // System.out.println();
    // bt.inOrderTraversal(root);
    // System.out.println();
    // bt.postOrderTraversal(root);
    // bt.levelOrderTraversal(root);
    // System.out.println(bt.height(root));
    // System.out.println(bt.count(root));
    // System.out.println(bt.sum(root));
    // System.out.println(bt.diameter2(root).dia);
    // System.out.println(bt.subTree(rt, root));
    // bt.kthLevel(root, 1, 4);
    // System.out.println(bt.levelOrder(root));
    // System.out.println(bt.lca(root, 6, 5).data);
    // System.out.println(bt.minDist(root, 4, 3));
    // bt.sumTree(root);
    // bt.preOrderTraversal(root);
    // System.out.println(bt.zigzagLevelOrder(root));
    bt.preOrderTraversal(root);
    System.out.println();
    bt.removeLeafNodes(root, 2);
    bt.preOrderTraversal(root);
  }
}