package com.codivora.education.twopointers.sortedsquares;

import java.util.Arrays;

public final class SortedSquares {

  private SortedSquares() {}

  static int[] sortedSquares(int[] sorted) {
    int n = sorted.length;
    int[] result = new int[n];
    int left = 0;
    int right = n - 1;
    int write = n - 1;
    System.out.println("  input = " + Arrays.toString(sorted));
    while (left <= right) {
      int leftSquare = sorted[left] * sorted[left];
      int rightSquare = sorted[right] * sorted[right];
      if (leftSquare > rightSquare) {
        result[write] = leftSquare;
        System.out.printf("    take left %d^2=%d -> index %d%n", sorted[left], leftSquare, write);
        left++;
      } else {
        result[write] = rightSquare;
        System.out.printf(
            "    take right %d^2=%d -> index %d%n", sorted[right], rightSquare, write);
        right--;
      }
      write--;
    }
    return result;
  }

  public static void main(String[] args) {
    System.out.println("=== Sorted Squares (biggest square hides at an end, O(n)) ===");

    int[] sorted = {-4, -1, 0, 3, 10};
    System.out.println("  result = " + Arrays.toString(sortedSquares(sorted)));
    System.out.println();

    int[] allNegative = {-7, -3, -1};
    System.out.println("  edge all negative = " + Arrays.toString(sortedSquares(allNegative)));
    System.out.println();

    int[] allPositive = {1, 2, 3};
    System.out.println("  edge all positive = " + Arrays.toString(sortedSquares(allPositive)));
    System.out.println();

    int[] single = {-5};
    System.out.println("  edge single = " + Arrays.toString(sortedSquares(single)));
  }
}
