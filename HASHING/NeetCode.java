import java.util.*;
public class NeetCode {
  //neetcode --> Encode and decode Arrays and Hashing
  public static String encode(List<String> strs) {
    StringBuilder str = new StringBuilder();
    for(int i=0; i<strs.size(); i++) {
      str.append(strs.get(i).length());
      str.append("#");
      str.append(strs.get(i));
    }
    return str.toString();
  }
  public static List<String> decode(String str) {
    List<String> strs = new ArrayList<>();
    int i=0;
    while(i < str.length()) {
      String size = "";
      while(str.charAt(i) != '#') {
        size += str.charAt(i);
        i++;
      }
      i++;
      int limit = i+(Integer.parseInt(size));
      String ans = str.substring(i, limit);
      i = limit;
      strs.add(ans);
    }
    return strs;
  }
  public static int[] product(int[] arr) {
    int[] ans = new int[arr.length];
    //prefix iteration
    int prefix = 1;
    for(int i=0; i<arr.length; i++) {
      ans[i] = prefix;
      prefix *= arr[i];
    }
    //postfix iteration
    int postfix = 1;
    for(int i=arr.length-1; i>=0; i--) {
      ans[i] *= postfix;
      postfix *= arr[i];
    }
    return ans;
  }
  public static int sequence(int[] arr) {
    HashSet<Integer> hs = new HashSet<>();
        for(int i=0; i<arr.length; i++) {
            if(!hs.contains(arr[i])) hs.add(arr[i]);
        }
        int count = 0, max = Integer.MIN_VALUE, flag = 0;
        for(int i=0; i<arr.length; i++) {
            if(!hs.contains((arr[i]-1))) {
                count = 1;
                flag = 1;
            }
            int n = 1;
            while(flag == 1) {
                if(!hs.contains(arr[i]+n)){
                  flag = 0;
                  break;
                }
                n++;
                count++;
            }
            max = Integer.max(count, max);
            count = 0;
        }
        return max;
  }
  public static List<List<Integer>> threeSum(int[] arr) {
    Arrays.sort(arr);
    int prev = arr[0] - 1;
    List<List<Integer>> ans = new ArrayList<List<Integer>>();
    for(int i=0; i<arr.length; i++) {
        if(prev == arr[i]) continue;
        prev = arr[i];
        List<List<Integer>> curr = (twoSum(arr, i+1, arr.length-1, -(arr[i])));
        if(curr.size() > 0) {
            for(int j=0; j<curr.size(); j++) {
                int m = curr.get(j).get(0);
                int n = curr.get(j).get(1);
                if(arr[i] + arr[m] + arr[n] == 0){
                    ArrayList<Integer> ar = new ArrayList<>();
                    ans.add(ar);
                    ar.add(arr[i]);
                    ar.add(arr[m]);
                    ar.add(arr[n]);
                }
            }
        }
    }
    return ans;
}
private static List<List<Integer>> twoSum(int[] arr, int l, int r, int target) {
    List<List<Integer>> ans = new ArrayList<List<Integer>>();
    while(l < r) {
        if(arr[l] + arr[r] == target) {
            ArrayList<Integer> ar = new ArrayList<>();
            ar.add(l);
            ar.add(r);
            ans.add(ar);
            
        }
        else if(arr[l] + arr[r] > target) r--;
        else l++; 
    }
    return ans;
} 
  public static void main(String[] args) {
    // List<String> strs = new ArrayList<>();
    // strs.add("Hello");
    // strs.add("Hi");
    // strs.add("are");
    // strs.add("you");
    // System.out.println(encode(strs));
    // System.out.println(decode("5#Hello2#Hi3#are3#you"));
    // int[] arr = {1, 2, 3, 4};
    // int[] ans = product(arr);
    // System.out.println();
    // for (int i : ans) {
    //   System.out.print(i + " ");
    // }
    // HashMap<int[], HashSet> hm = new HashMap<>();
    // int i =1 , j = 2; 
    // int[] curr= {i, j};
    // if(!hm.containsKey((new int[]{i,j}))){
    //   hm.put((new int[]{i,j}), new HashSet<>());
    // }
    // HashSet<Integer> h = new HashSet<>();
    // System.out.println(h.contains(3));
    // int arr[] = {100, 4, 200, 1, 3, 2};
    // System.out.println(sequence(arr));
    // int x = 4;
    // System.out.println(-(x));
    int arr[] = {-1, 0, 1, 2, -1, -4};
    System.out.println(threeSum(arr));
  }
}