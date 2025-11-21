public class nQueens {
  public static void printBoard(char[][] board) {
    System.out.println("-------Chess Board--------");
    for (int i = 0; i < board.length; i++) {
      for (int j = 0; j < board[0].length; j++) {
        System.out.print(board[i][j]);
        
      }
      System.out.println();
    }
    return;
  }
  public static boolean isSafe(char[][] board, int row, int col) {
    //up (vertical)
    for (int i = row-1; i >= 0; i--) {
      if(board[i][col] == 'Q') {
        return false;
      }
    }
    //dia-left
    for (int i = row-1, j= col-1; i >= 0 && j >= 0; i--, j--) {
      if(board[i][j] == 'Q') {
        return false;
      }
    }
    //dia-right
    for (int i = row-1, j= col+1; i >= 0 && j < board.length; i--, j++) {
      if(board[i][j] == 'Q') {
        return false;
      }
    }

    return true;
  }
  static int count = 0;
  public static void nQueens(char[][] board, int row) {
    if(row == board.length) {
      // printBoard(board);// all ways
      count++;// count of possible ways

      return;
    }
    // for (int i = 0; i < board.length; i++) {//first step on notes
    //     board[row][i] = 'Q';
    //     nQueens(board, row+1);
    //     board[row][i] = 'x';
    // }
    for (int i = 0; i < board.length; i++) {
      if(isSafe(board, row, i)) {//second step on notes
        board[row][i] = 'Q';
        nQueens(board, row+1);
        board[row][i] = 'X';
      }
    }
  }
  public static boolean nQueens2(char[][] board, int row) {// is it possible for given nxn board
    if(row == board.length) {
      return true;
    }
    for (int i = 0; i < board.length; i++) {
      if(isSafe(board, row, i)) {
        board[row][i] = 'Q';
        if(nQueens2(board, row+1)) {
          return true;
        }
        board[row][i] = 'X';
      }
    }
    return false;
  }
  public static void main(String[] args) {
    int n = 5;
    char board[][] = new char[n][n];
    for (int i = 0; i < n; i++) {
      for (int j = 0; j < n; j++) {
        board[i][j] = 'X';
      }
    }
    // System.out.println(count);
    System.out.println(nQueens2(board, 0));
    // System.out.println(count);
  }
}
