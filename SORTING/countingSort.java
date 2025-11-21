public class countingSort {
  public static void countingSort(int arr[]) {
    int range = Integer.MIN_VALUE;
    for (int i : arr) {// to find the largest in the array
      range = Math.max(range, i);
    }
    //frequency array
    int freq[] = new int[range+1];//higest number in array == range
    for(int i=0;i<arr.length;i++) {//loopRange is based on the size of the array
      freq[arr[i]]++;               // to sort
    }
    //sorting takes place
    int index = 0;
    for(int i=0;i<=range;i++) {//loopRange is based on the freq array
      while (freq[i] > 0) {
        arr[index] = i;
        freq[i]--;
        index++;
      }
    }
    for (int i : arr) {
      System.out.print(i + "  ");
    }
  }
  public static void main(String[] args) {
    int arr[] = {1,4,1,3,2,4,3,7};
    countingSort(arr);
  }
}
