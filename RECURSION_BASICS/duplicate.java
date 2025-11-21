public class duplicate {
  public static void removeDuplicate(String str, StringBuilder sb, int idx, boolean map[]) {
    if(idx == str.length()) {
      System.out.println(sb);
      return;
    }
    int mapIdx = str.charAt(idx) - 'a';
    if(map[mapIdx] != true) {
      map[mapIdx] = true;
      sb.append(str.charAt(idx));
    } 
    removeDuplicate(str, sb, idx+1, map);
  }
  public static void main(String[] args) {
    String str = "appnnacollege";
    boolean map[] = new boolean[26];
    StringBuilder sb = new StringBuilder();
    removeDuplicate(str, sb, 0, map);
  }
}
