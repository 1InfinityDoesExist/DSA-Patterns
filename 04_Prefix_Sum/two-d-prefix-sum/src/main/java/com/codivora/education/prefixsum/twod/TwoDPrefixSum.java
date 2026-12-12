package com.codivora.education.prefixsum.twod;

import java.util.Arrays;

public final class TwoDPrefixSum {

  private final int[][] prefix;

  TwoDPrefixSum(int[][] matrix) {
    int rows = matrix.length;
    int cols = matrix[0].length;
    prefix = new int[rows + 1][cols + 1];
    for (int r = 0; r < rows; r++) {
      for (int c = 0; c < cols; c++) {
        prefix[r + 1][c + 1] = matrix[r][c] + prefix[r][c + 1] + prefix[r + 1][c] - prefix[r][c];
      }
    }
  }

  int sumRegion(int row1, int col1, int row2, int col2) {
    return prefix[row2 + 1][col2 + 1]
        - prefix[row1][col2 + 1]
        - prefix[row2 + 1][col1]
        + prefix[row1][col1];
  }

  public static void main(String[] args) {
    System.out.println("=== 2-D Prefix Sum (summed-area table): O(1) rectangle queries ===");

    int[][] matrix = {
      {3, 0, 1, 4, 2},
      {5, 6, 3, 2, 1},
      {1, 2, 0, 1, 5},
      {4, 1, 0, 1, 7},
      {1, 0, 3, 0, 5}
    };
    TwoDPrefixSum engine = new TwoDPrefixSum(matrix);
    System.out.println("  matrix:");
    for (int[] row : matrix) {
      System.out.println("    " + Arrays.toString(row));
    }
    System.out.println();

    System.out.println("  sumRegion(2,1,4,3) = " + engine.sumRegion(2, 1, 4, 3) + " (expect 8)");
    System.out.println("  sumRegion(1,1,2,2) = " + engine.sumRegion(1, 1, 2, 2) + " (expect 11)");
    System.out.println("  sumRegion(1,2,2,4) = " + engine.sumRegion(1, 2, 2, 4) + " (expect 12)");
    System.out.println("  sumRegion(0,0,4,4) whole = " + engine.sumRegion(0, 0, 4, 4));
    System.out.println();

    int[][] single = {{9}};
    System.out.println("  edge 1x1 region = " + new TwoDPrefixSum(single).sumRegion(0, 0, 0, 0));
  }
}
