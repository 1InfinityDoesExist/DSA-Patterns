package com.codivora.education.dp.paths;

import java.util.Arrays;

public final class UniquePaths {

  private UniquePaths() {}

  static int tableFull(int rows, int cols) {
    int[][] dp = new int[rows][cols];
    for (int[] row : dp) {
      Arrays.fill(row, 1);
    }
    for (int r = 1; r < rows; r++) {
      for (int c = 1; c < cols; c++) {
        dp[r][c] = dp[r - 1][c] + dp[r][c - 1];
      }
    }
    return dp[rows - 1][cols - 1];
  }

  static int spaceOptimized(int rows, int cols) {
    int[] row = new int[cols];
    Arrays.fill(row, 1);
    for (int r = 1; r < rows; r++) {
      for (int c = 1; c < cols; c++) {
        row[c] += row[c - 1];
      }
    }
    return row[cols - 1];
  }

  static int withObstacles(int[][] grid) {
    int rows = grid.length;
    int cols = grid[0].length;
    int[][] dp = new int[rows][cols];
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        if (grid[r][c] == 1) {
          dp[r][c] = 0;
        } else if (r == 0 && c == 0) {
          dp[r][c] = 1;
        } else {
          int fromTop = r > 0 ? dp[r - 1][c] : 0;
          int fromLeft = c > 0 ? dp[r][c - 1] : 0;
          dp[r][c] = fromTop + fromLeft;
        }
      }
    }
    return dp[rows - 1][cols - 1];
  }

  public static void main(String[] args) {
    System.out.println("=== Unique Paths (LC 62): robot moves only RIGHT or DOWN ===");
    System.out.println("  STATE dp[r][c]=ways to reach (r,c) = dp[r-1][c] + dp[r][c-1]");
    System.out.println();

    int rows = 3;
    int cols = 3;
    int[][] dp = new int[rows][cols];
    for (int[] row : dp) {
      Arrays.fill(row, 1);
    }
    for (int r = 1; r < rows; r++) {
      for (int c = 1; c < cols; c++) {
        dp[r][c] = dp[r - 1][c] + dp[r][c - 1];
      }
    }
    System.out.println("  3x3 grid table:");
    for (int[] row : dp) {
      System.out.println("    " + Arrays.toString(row));
    }
    System.out.println("  paths = " + tableFull(3, 3));
    System.out.println("  space-optimized (one row) = " + spaceOptimized(3, 3));
    System.out.println();

    System.out.println("  larger: 3x7 grid -> " + tableFull(3, 7) + " paths");
    System.out.println();

    System.out.println("  Unique Paths II (obstacle at center of 3x3):");
    int[][] blocked = {{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
    System.out.println("    paths = " + withObstacles(blocked));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    1x1 grid            -> " + tableFull(1, 1));
    System.out.println("    single row 1x5      -> " + tableFull(1, 5));
    System.out.println("    start blocked       -> " + withObstacles(new int[][] {{1, 0}, {0, 0}}));
  }
}
