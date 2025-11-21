public class compression {
  public static String compression(String str) {
    StringBuilder sb = new StringBuilder("");
    // int count = 1;///my code 
    // for (int i = 1; i < str.length(); i++) {
    //   if(str.charAt(i) == str.charAt(i-1)) {
    //     count++;
    //   }else {
    //     if(count == 1) {
    //       sb.append(str.charAt(i-1));
    //     }else {
    //       sb.append(str.charAt(i-1));
    //       sb.append(count);
    //       count=1;
    //     }
    //   }
    // }
    // sb.append(str.charAt(str.length()-1));
    // if(count > 1) 
    for (int i = 0; i < str.length(); i++) {
      Integer count = 1;
      while (i<str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
        count++;
        i++;
      }
      sb.append(str.charAt(i));
      if(count > 1) sb.append(count.toString());
    }
    return sb.toString();
  }
  public static void main(String[] args) {
    String str = "abbccd";
    System.out.println(compression(str));
  }
}
