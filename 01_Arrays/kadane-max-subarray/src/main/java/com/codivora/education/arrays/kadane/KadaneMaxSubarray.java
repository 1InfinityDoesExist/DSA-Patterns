package com.codivora.education.arrays.kadane;

import java.util.Arrays;

public final class KadaneMaxSubarray {

  private KadaneMaxSubarray() {}

  record Result(int sum, int start, int end) {}

  static Result maxSubarray(int[] arr) {
    int best = arr[0];
    int current = arr[0];
    int bestStart = 0;
    int bestEnd = 0;
    int currentStart = 0;
    System.out.println("  kadane trace on " + Arrays.toString(arr));
    for (int i = 1; i < arr.length; i++) {
      if (current < 0) {
        current = arr[i];
        currentStart = i;
      } else {
        current += arr[i];
      }
      if (current > best) {
        best = current;
        bestStart = currentStart;
        bestEnd = i;
      }
      System.out.printf(
          "    i=%d val=%d current=%d best=%d window=[%d,%d]%n",
          i, arr[i], current, best, bestStart, bestEnd);
    }
    return new Result(best, bestStart, bestEnd);
  }

  static int maxSubarrayAllNegative(int[] arr) {
    int best = arr[0];
    int current = arr[0];
    for (int i = 1; i < arr.length; i++) {
      current = Math.max(arr[i], current + arr[i]);
      best = Math.max(best, current);
    }
    return best;
  }

  public static void main(String[] args) {
    System.out.println("=== Kadane's Algorithm: maximum subarray sum (O(n) time, O(1) space) ===");

    int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
    Result result = maxSubarray(arr);
    System.out.printf(
        "  max sum = %d over subarray %s%n",
        result.sum(), Arrays.toString(Arrays.copyOfRange(arr, result.start(), result.end() + 1)));
    System.out.println();

    int[] allNegative = {-8, -3, -6, -2, -5, -4};
    System.out.println("  edge all-negative max = " + maxSubarrayAllNegative(allNegative));
    System.out.println();

    int[] single = {7};
    System.out.println("  edge single element = " + maxSubarray(single).sum());
    System.out.println();

    int[] allPositive = {1, 2, 3, 4};
    System.out.println("  edge all-positive (whole array) = " + maxSubarray(allPositive).sum());
  }
}
