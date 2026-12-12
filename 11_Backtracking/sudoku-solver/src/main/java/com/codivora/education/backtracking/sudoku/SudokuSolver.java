package com.codivora.education.backtracking.sudoku;

public final class SudokuSolver {

  private SudokuSolver() {}

  static boolean solve(char[][] board) {
    for (int row = 0; row < 9; row++) {
      for (int col = 0; col < 9; col++) {
        if (board[row][col] != '.') {
          continue;
        }
        for (char candidate = '1'; candidate <= '9'; candidate++) {
          if (!isValid(board, row, col, candidate)) {
            continue;
          }
          board[row][col] = candidate;
          if (solve(board)) {
            return true;
          }
          board[row][col] = '.';
        }
        return false;
      }
    }
    return true;
  }

  private static boolean isValid(char[][] board, int row, int col, char candidate) {
    int boxRow = row - row % 3;
    int boxCol = col - col % 3;
    for (int i = 0; i < 9; i++) {
      if (board[row][i] == candidate) {
        return false;
      }
      if (board[i][col] == candidate) {
        return false;
      }
      if (board[boxRow + i / 3][boxCol + i % 3] == candidate) {
        return false;
      }
    }
    return true;
  }

  private static char[][] puzzle() {
    String[] rows = {
      "53..7....",
      "6..195...",
      ".98....6.",
      "8...6...3",
      "4..8.3..1",
      "7...2...6",
      ".6....28.",
      "...419..5",
      "....8..79"
    };
    char[][] board = new char[9][9];
    for (int r = 0; r < 9; r++) {
      board[r] = rows[r].toCharArray();
    }
    return board;
  }

  private static void print(char[][] board) {
    for (int r = 0; r < 9; r++) {
      StringBuilder line = new StringBuilder("    ");
      for (int c = 0; c < 9; c++) {
        line.append(board[r][c]);
        line.append(c % 3 == 2 && c < 8 ? " | " : " ");
      }
      System.out.println(line);
      if (r % 3 == 2 && r < 8) {
        System.out.println("    ------+-------+------");
      }
    }
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Sudoku Solver (LC 37): try 1-9 per empty cell, recurse, undo on failure ===");
    System.out.println(
        "  prune = a candidate that clashes with its row, column, or 3x3 box is skipped.");
    System.out.println(
        "  returning false triggers the un-choose (cell back to '.') and the next digit.");
    System.out.println();

    char[][] board = puzzle();
    System.out.println("  puzzle:");
    print(board);
    System.out.println();

    boolean solved = solve(board);
    System.out.println("  solved = " + solved);
    System.out.println("  solution:");
    print(board);
  }
}
