package com.codivora.education.arrays.product;

import java.util.Arrays;

public final class ProductExceptSelf {

  private ProductExceptSelf() {}

  static int[] productExceptSelf(int[] arr) {
    int n = arr.length;
    int[] output = new int[n];
    output[0] = 1;
    for (int i = 1; i < n; i++) {
      output[i] = output[i - 1] * arr[i - 1];
    }
    System.out.println("  after prefix pass  = " + Arrays.toString(output));
    int suffix = 1;
    for (int i = n - 1; i >= 0; i--) {
      output[i] *= suffix;
      suffix *= arr[i];
      System.out.printf("    i=%d suffix now=%d output=%s%n", i, suffix, Arrays.toString(output));
    }
    return output;
  }

  public static void main(String[] args) {
    System.out.println("=== Product of Array Except Self (O(n) time, O(1) extra, no division) ===");

    int[] arr = {1, 2, 3, 4};
    System.out.println("  input = " + Arrays.toString(arr));
    System.out.println("  result = " + Arrays.toString(productExceptSelf(arr)));
    System.out.println();

    int[] withZero = {2, 0, 4, 5};
    System.out.println("  edge single-zero input = " + Arrays.toString(withZero));
    System.out.println("  result = " + Arrays.toString(productExceptSelf(withZero)));
    System.out.println();

    int[] twoZeros = {0, 3, 0};
    System.out.println("  edge two-zero input = " + Arrays.toString(twoZeros));
    System.out.println("  result = " + Arrays.toString(productExceptSelf(twoZeros)));
    System.out.println();

    int[] negatives = {-1, 2, -3, 4};
    System.out.println("  edge negatives = " + Arrays.toString(productExceptSelf(negatives)));
  }
}
