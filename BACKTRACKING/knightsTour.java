public class knightsTour {

  public static boolean isValid(int board[][], int row, int col, int moveX, int moveY) {
      int newRow = row + moveX;
      int newCol = col + moveY;
      int boardSize = board.length;

      // Check if new position is valid
      if (newRow >= 0 && newRow < boardSize && newCol >= 0 && newCol < boardSize && board[newRow][newCol] == 0) {
          return true;
      }
      return false;
  }

  public static boolean tour(int board[][], int moveNumber, int row, int col) {
      if (moveNumber == board.length * board.length) {
          return true; // Base case: All cells are visited
      }

      // Reordered moves
      int dX[] = {2, 1, -1, -2, -2, -1, 1, 2};
      int dY[] = {1, 2, 2, 1, -1, -2, -2, -1};

      for (int i = 0; i < 8; i++) {
          int nextRow = row + dX[i];
          int nextCol = col + dY[i];

          if (isValid(board, row, col, dX[i], dY[i])) {
              board[nextRow][nextCol] = moveNumber;

              if (tour(board, moveNumber + 1, nextRow, nextCol)) {
                  return true;
              }

              // Backtracking
              board[nextRow][nextCol] = 0;
          }
      }
      return false; // If no moves lead to a solution
  }

  public static void main(String[] args) {
      int n = 5; // Board size
      int board[][] = new int[n][n];

      // Initialize board with 0
      for (int i = 0; i < n; i++) {
          for (int j = 0; j < n; j++) {
              board[i][j] = 0;
          }
      }

      // Start the knight from top-left corner
      board[0][0] = 1; // Mark the first move

      if (tour(board, 2, 0, 0)) {
          System.out.println("Knight's Tour found:");
      } else {
          System.out.println("No solution exists.");
      }

      // Print the board
      for (int i = 0; i < n; i++) {
          for (int j = 0; j < n; j++) {
              System.out.print(board[i][j] + " ");
          }
          System.out.println();
      }
  }
}
