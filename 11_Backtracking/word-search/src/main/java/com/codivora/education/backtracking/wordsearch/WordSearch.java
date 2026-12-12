package com.codivora.education.backtracking.wordsearch;

public final class WordSearch {

  private WordSearch() {}

  static boolean exist(char[][] board, String word) {
    for (int row = 0; row < board.length; row++) {
      for (int col = 0; col < board[0].length; col++) {
        if (dfs(board, row, col, word, 0)) {
          return true;
        }
      }
    }
    return false;
  }

  private static boolean dfs(char[][] board, int row, int col, String word, int index) {
    if (index == word.length()) {
      return true;
    }
    if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
      return false;
    }
    if (board[row][col] != word.charAt(index)) {
      return false;
    }
    char original = board[row][col];
    board[row][col] = '#';
    boolean found =
        dfs(board, row + 1, col, word, index + 1)
            || dfs(board, row - 1, col, word, index + 1)
            || dfs(board, row, col + 1, word, index + 1)
            || dfs(board, row, col - 1, word, index + 1);
    board[row][col] = original;
    return found;
  }

  private static char[][] grid() {
    return new char[][] {
      {'A', 'B', 'C', 'E'},
      {'S', 'F', 'C', 'S'},
      {'A', 'D', 'E', 'E'}
    };
  }

  private static void printGrid(char[][] board) {
    for (char[] rowChars : board) {
      System.out.print("    ");
      for (char cell : rowChars) {
        System.out.print(cell + " ");
      }
      System.out.println();
    }
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Word Search (LC 79): DFS from each cell, mark visited, un-mark on return ===");
    System.out.println("  choose = mark cell '#'; un-choose = restore original letter.");
    System.out.println("  prune the instant board[r][c] != word char (dead prefix).");
    System.out.println();

    char[][] board = grid();
    printGrid(board);
    System.out.println();

    String[] words = {"ABCCED", "SEE", "ABCB", "SFCS", "ADEE"};
    for (String word : words) {
      boolean found = exist(grid(), word);
      System.out.printf("    exist(\"%s\") = %b%n", word, found);
    }
    System.out.println();

    System.out.println("  edge cases:");
    System.out.printf("    single cell {A}, word \"A\" -> %b%n", exist(new char[][] {{'A'}}, "A"));
    System.out.printf(
        "    word longer than board can supply \"AAAAAAAAAAAA\" -> %b%n",
        exist(grid(), "AAAAAAAAAAAA"));
  }
}
