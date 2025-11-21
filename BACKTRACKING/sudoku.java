public class sudoku {
  public static boolean isSafe(int sudoku[][], int row, int col, int n) {
    //row check
    for (int i = 0; i <= 8; i++) {
      if(sudoku[row][i] == n) return false;
    }
    //col check
    for (int i = 0; i <= 8; i++) {
      if(sudoku[i][col] == n) return false;
    }
    //3x3 mat check
    int srRow = (row/3) * 3;
    int srCol = (col/3) * 3;

    for (int i = srRow; i < srRow+3; i++) {
      for (int j = srCol; j < srCol+3; j++) {
        if(sudoku[i][j] == n) return false;
      }
    }

    return true;
  }
  public static boolean sudokuSolver(int sudoku[][], int row, int col) {
    if(row == 9) {//when the row hits out of bound
      return true;
    }
    int nextCol = col+1, nextRow=row;
    if(col+1 == 9) {//next row change
      nextCol=0;
      nextRow = row+1;
    }
    //if there is a placed value already
    if(sudoku[row][col] != 0) {
      return sudokuSolver(sudoku, nextRow, nextCol);
    }
    //if not, we place the right and suitable number on that spot;
    for (int i = 1; i <=9; i++) {
        if(isSafe(sudoku, row, col, i)) {
          sudoku[row][col] = i;
          if(sudokuSolver(sudoku, nextRow, nextCol)) {
            return true;
          }
        }
        //backtracking
        sudoku[row][col] = 0;
    }
    return false;
  }
  public static void main(String[] args) {
    int sudoku[][] = {{0,0,8,0,0,0,0,0,0},
                      {4,9,0,1,5,7,0,0,2},
                      {0,0,3,0,0,4,1,9,0},
                      {1,8,5,0,6,0,0,2,0},
                      {0,0,0,0,2,0,0,6,0},
                      {9,6,0,4,0,5,3,0,0},
                      {0,3,0,0,7,2,0,0,4},
                      {0,4,9,0,3,0,0,5,7},
                      {8,2,7,0,0,9,0,1,3}};
    System.out.println(sudokuSolver(sudoku, 0, 0));
    for (int i = 0; i < sudoku.length; i++) {
      for (int j = 0; j < sudoku.length; j++) {
        System.out.print(sudoku[i][j] + " ");
      }
      System.out.println();
    }
  }
}
