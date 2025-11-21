public class sortedMatrix {
  public static void search(int[][] mat, int key) {
    int row = 0, col = mat[0].length-1;

    while(row < mat.length && col >= 0) {
      if(mat[row][col] == key) {
        System.out.println("Your key is found at "+ row +", "+ col+ ".");
        return;
      }else if(mat[row][col] > key) {
        //left
        col--;
      }
      else row++;//bottom
    }
    System.out.println("There is no key");
  }
  public static void main(String[] args) {
    int mat[][] = {{10,20,30,40},
                  {15,25,35,45},
                  {27,29,37,48},
                  {32,33,39,50}};

    search(mat, 33);
  }
}
