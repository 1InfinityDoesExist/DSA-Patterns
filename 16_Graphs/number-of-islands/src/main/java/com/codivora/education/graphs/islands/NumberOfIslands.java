package com.codivora.education.graphs.islands;

public final class NumberOfIslands {

  private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

  private NumberOfIslands() {}

  static int count(char[][] grid) {
    if (grid.length == 0 || grid[0].length == 0) {
      return 0;
    }
    char[][] copy = deepCopy(grid);
    int islands = 0;
    for (int row = 0; row < copy.length; row++) {
      for (int col = 0; col < copy[0].length; col++) {
        if (copy[row][col] == '1') {
          islands++;
          flood(copy, row, col);
        }
      }
    }
    return islands;
  }

  private static void flood(char[][] grid, int row, int col) {
    if (row < 0
        || row >= grid.length
        || col < 0
        || col >= grid[0].length
        || grid[row][col] != '1') {
      return;
    }
    grid[row][col] = '0';
    for (int[] direction : DIRECTIONS) {
      flood(grid, row + direction[0], col + direction[1]);
    }
  }

  private static char[][] deepCopy(char[][] grid) {
    char[][] copy = new char[grid.length][];
    for (int i = 0; i < grid.length; i++) {
      copy[i] = grid[i].clone();
    }
    return copy;
  }

  private static char[][] toGrid(String[] rows) {
    char[][] grid = new char[rows.length][];
    for (int i = 0; i < rows.length; i++) {
      grid[i] = rows[i].toCharArray();
    }
    return grid;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Number of Islands: flood-fill DFS per unvisited land cell (LC 200) ===");
    System.out.println();

    char[][] grid = toGrid(new String[] {"11000", "11000", "00100", "00011"});
    System.out.println("  grid:");
    for (char[] row : grid) {
      System.out.println("    " + new String(row));
    }
    System.out.println(
        "  islands = " + count(grid) + "  (top-left block, single cell, bottom-right pair)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    all water        -> " + count(toGrid(new String[] {"000", "000"})));
    System.out.println("    all land (1 big) -> " + count(toGrid(new String[] {"111", "111"})));
    System.out.println(
        "    diagonal only    -> "
            + count(toGrid(new String[] {"10", "01"}))
            + "  (diagonals are NOT connected)");
    System.out.println("    empty grid       -> " + count(new char[0][0]));
  }
}
