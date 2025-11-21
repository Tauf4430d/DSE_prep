public class RoatateArrByK {

    public static void rotateclockwise(int[] arr, int k){
        int n = arr.length;
        if (n == 0) return;

        k = k % n;
        int i, j;

        // reverse last k elements
        for (i = n - k, j = n - 1; i < j; i++, j--){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        // reverse first n-k elements
        for (i = 0, j = n - k - 1; i < j; i++, j--){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        // reverse the entire array
        for (i = 0, j = n - 1; i < j; i++, j--){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int k = 2; 
        rotateclockwise(arr, k); 

        for (int it : arr) {
            System.out.print(it + " ");
        }
    }
} 
  

