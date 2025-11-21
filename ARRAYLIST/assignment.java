import java.util.*;
public class assignment {
  public static boolean isMonotonic(ArrayList<Integer> arr) {
    boolean inc = true, decc = true;
    for (int i = 0; i < arr.size()-1; i++) {//
      if(arr.get(i) > arr.get(i+1)) inc = false;//either increasing monotonic 
      if(arr.get(i) < arr.get(i+1)) decc = false;//either decreasing monotonic
    }
    return inc || decc;
  }
  public static ArrayList<Integer> lonely(ArrayList<Integer> arr) {
    int n = arr.size();
    Collections.sort(arr);
    ArrayList<Integer> arr1 = new ArrayList<>();
    for (int i = 1; i < n-1; i++) {
      if(arr.get(i-1) + 1 < arr.get(i) && arr.get(i) + 1 < arr.get(i+1)) {// both makes sure that i-1 is not a precedent element to curr or i+1 is a not 
        arr1.add(arr.get(i));//lonely numbers r added //a next number of curr.
      }
    }
    if(arr.get(0)+1 < arr.get(1)) arr1.add(arr.get(0));//if 0th+1 is lesser that 1st ,it means it is lonely cause if it wasn't lonely it would've equal and not less than
    if(arr.get(n-1) > arr.get(n-2)+1) arr1.add(arr.get(n-1));
    return arr1; 
  }
  public static int freqNumber(int[] arr, int key) {
    int arr1[] = new int[1000];

    for (int i = 0; i < arr.length-1; i++) {
      if(arr[i] == key) {
        arr1[arr[i+1]-1]++;
      }
    }
    int max = Integer.MIN_VALUE, maxC = 0;
    for (int i = 0; i < 1000; i++) {
      if(arr1[i] > max) {
        max = arr1[i];
        maxC = i+1;
      }
    }
    return maxC;
  }
  public static ArrayList<Integer> permutate(int n) {
    int arr[] = new int[n];
    while (true) {
      for (int i = 1; i <= n; i++) {
        
      }
    }
  }
  public static boolean check(ArrayList<Integer> arr) {
    for (int k = 1; k < arr.size()-1; k++) {
      for (int i = 0; i < k; i++) {
        for (int j = arr.size()-1; j > k; j--) {
          if(arr.get(k)*2 == arr.get(i)+arr.get(j)) {
            return false;
          }
        }
      }
    }
    return true;
  }
  public static void main(String[] args) {
    // ArrayList<Integer> arr = new ArrayList<>();
    // arr.add(1);
    // arr.add(1);
    // arr.add(3);
    // arr.add(4);
    // arr.add(4);
    // arr.add(1);
    // arr.add(3);
    // arr.add(5);
    // arr.add(3);
    // System.out.println(lonely(arr));
    // int arr[] = {1,100,200,1,100,2,100,2,100,2,100,2,100,2};
    // // System.out.println(freqNumber(arr, 100));
    // int arr[] = {2,1,4,3};
    // ArrayList<Integer> arr = new ArrayList<>();
    // arr.add(2);
    // arr.add(1);
    // arr.add(4);
    // arr.add(3);
    // arr.add(5);
    // System.out.println(check(arr));

  }
}