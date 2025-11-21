public class recursionBasics {
  public static boolean checSort(int arr[], int i) {
    if(i == arr.length-1) {//base case
      return true;
    }
    if(arr[i] > arr[i+1]) {// work done on current call
      return false;
    }
    return checSort(arr, i+1);//next call
  }
  public static int firstOcc(int arr[], int i, int key) {
    if(i == arr.length) {//base case
      return -1;
    }
    if(arr[i] == key) {//some work on current call
      return i;
    }
    return firstOcc(arr, i+1, key);
  }
  public static int lastOcc(int arr[], int i, int key) {
    if(i == arr.length) {//base case
      return -1;
    }
    int isFound = lastOcc(arr, i+1, key);
    if(isFound == -1 && arr[i] == key) {
      return i;
    }
    return isFound;
  }
  public static int power(int n, int x) {
    if(n== 0) return 1;
    return x*power(n-1, x)  ;
  }
  public static int optimizedPower(int n, int x) {
    if(n== 0) return 1;
    int pow = optimizedPower(n/2, x);
    int power = pow * pow;// if done directly using function call 
    if(n % 2 != 0) {      // it still would be O(n)
      power = x * power;
    }
    return power;
  }
  public static void main(String[] args) {
    int arr[] = {1,6,2,3,4,6,6};
    System.out.println(optimizedPower(10,2));
  }
}