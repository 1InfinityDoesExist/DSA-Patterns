package com.codivora.education.binarysearch.matrix;

import java.util.Arrays;

public final class Search2dMatrix {

  private Search2dMatrix() {}

  static boolean searchFlattened(int[][] m, int target) {
    int rows = m.length;
    int cols = m[0].length;
    int lo = 0;
    int hi = rows * cols - 1;
    while (lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      int value = m[mid / cols][mid % cols];
      System.out.printf("    flat mid=%d -> (%d,%d)=%d%n", mid, mid / cols, mid % cols, value);
      if (value == target) {
        return true;
      }
      if (value < target) {
        lo = mid + 1;
      } else {
        hi = mid - 1;
      }
    }
    return false;
  }

  static boolean searchStaircase(int[][] m, int target) {
    int row = 0;
    int col = m[0].length - 1;
    while (row < m.length && col >= 0) {
      int value = m[row][col];
      System.out.printf("    at (%d,%d)=%d%n", row, col, value);
      if (value == target) {
        return true;
      }
      if (value > target) {
        col--;
      } else {
        row++;
      }
    }
    return false;
  }

  static void print(int[][] m) {
    for (int[] row : m) {
      System.out.println("    " + Arrays.toString(row));
    }
  }

  public static void main(String[] args) {
    System.out.println("=== Search a 2-D matrix ===");
    System.out.println("  LC 74 (row starts above prev end): one folded sorted list -> flatten,");
    System.out.println(
        "  flat index k maps to (k/cols, k%cols), run the plain template. O(log(m*n)).");
    System.out.println();

    int[][] flat = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
    print(flat);
    System.out.println("  searchFlattened(3) -> " + searchFlattened(flat, 3));
    System.out.println("  searchFlattened(13) -> " + searchFlattened(flat, 13));
    System.out.println();

    System.out.println("  LC 240 staircase (rows AND cols sorted, NOT one list):");
    System.out.println("  start top-right, > t go left, < t go down. O(m+n).");
    int[][] stair = {{1, 4, 7, 11}, {2, 5, 8, 12}, {3, 6, 9, 16}, {10, 13, 14, 17}};
    print(stair);
    System.out.println("  searchStaircase(5) -> " + searchStaircase(stair, 5));
    System.out.println("  searchStaircase(15) -> " + searchStaircase(stair, 15));
  }
}
