package com.codivora.education.slidingwindow.fixedwindow;

import java.util.Arrays;

public final class FixedWindowMaxSum {

  private FixedWindowMaxSum() {}

  static int maxSum(int[] arr, int k) {
    if (arr.length < k) {
      return -1;
    }
    int windowSum = 0;
    for (int i = 0; i < k; i++) {
      windowSum += arr[i];
    }
    int best = windowSum;
    System.out.printf("  initial window [0..%d] sum=%d%n", k - 1, windowSum);
    for (int right = k; right < arr.length; right++) {
      windowSum += arr[right] - arr[right - k];
      if (windowSum > best) {
        best = windowSum;
      }
      System.out.printf(
          "    slide to [%d..%d]: +%d -%d -> sum=%d best=%d%n",
          right - k + 1, right, arr[right], arr[right - k], windowSum, best);
    }
    return best;
  }

  static double maxAverage(int[] arr, int k) {
    return maxSum(arr, k) / (double) k;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Fixed-Size Window: max sum of k consecutive (O(n), add-one drop-one) ===");

    int[] arr = {2, 1, 5, 1, 3, 2};
    int k = 3;
    System.out.println("  arr = " + Arrays.toString(arr) + " k=" + k);
    System.out.println("  max sum = " + maxSum(arr, k));
    System.out.println("  max average = " + maxAverage(arr, k));
    System.out.println();

    int[] withNegatives = {-1, -2, 4, -1, 5, -3};
    System.out.println("  with negatives arr = " + Arrays.toString(withNegatives) + " k=2");
    System.out.println("  max sum = " + maxSum(withNegatives, 2));
    System.out.println();

    int[] tooShort = {1, 2};
    System.out.println("  edge k > length returns " + maxSum(tooShort, 5));
    int[] whole = {4, 4, 4};
    System.out.println("  edge k == length = " + maxSum(whole, 3));
  }
}
