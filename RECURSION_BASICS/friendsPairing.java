public class friendsPairing {
  public static int pair(int n) {
    if(n == 1 || n == 2) {//if n is 1 then it is a valid way .
      return n;// if n is 2 there are 2 valid ways from the start 
    }//not only now . like the whole contribution
    return pair(n-1) + (n-1) * pair(n-2);
    // the pair(n-1) part is choice of being single and the ((n-1) * pair(n-2))
    //part is choice of being paired . now if 'a' is person he has n-1 choices 
    // to make a pair with him. so we find ways of pairing for (n-2) as there 
    //is two person involved and multiply it to (n-1) as the 'a' can choose from
    // (n-1) choices like 'a,b', 'a,c' . 
  }
  public static void main(String[] args) {
    System.out.println(pair(4));;
  }
}
