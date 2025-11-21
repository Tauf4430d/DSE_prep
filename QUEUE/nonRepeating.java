import java.util.*;

public class nonRepeating {
  public static void check(String str) {
    java.util.Queue<Character> q = new LinkedList<>();
    int freq[] = new int[26];

    for (int i = 0; i < str.length(); i++) {
      char ch = str.charAt(i);
      q.add(ch);
      freq[ch-'a']++;

      // while (!q.isEmpty()) {//my approach
      //   if(freq[q.peek()-'a'] == 1) {
      //     System.out.println(q.peek());
      //     break;
      //   }
      //   q.remove();
      // }
      // if(q.isEmpty()){
      //   System.out.println(-1);
      // }
      while (!q.isEmpty() && freq[q.peek()-'a'] > 1) {//shraddha's approach
        q.remove();
      }
      if(q.isEmpty()){
        System.out.println(-1);
      }else{
        System.out.println(q.peek());
      }
    }
  }
  public static void main(String[] args) {
    String str = "aabccxb";
    check(str);
  }
}
