package com.codivora.education.arrays.dutchflag;

import java.util.Arrays;

public final class DutchNationalFlag {

  private DutchNationalFlag() {}

  static void sortThreeValues(int[] arr) {
    int low = 0;
    int mid = 0;
    int high = arr.length - 1;
    System.out.println("  sorting " + Arrays.toString(arr));
    while (mid <= high) {
      switch (arr[mid]) {
        case 0 -> {
          swap(arr, low, mid);
          System.out.printf(
              "    arr[mid]=0 -> swap(low=%d, mid=%d): %s%n", low, mid, Arrays.toString(arr));
          low++;
          mid++;
        }
        case 1 -> {
          System.out.printf("    arr[mid]=1 -> leave, advance mid=%d%n", mid);
          mid++;
        }
        default -> {
          swap(arr, mid, high);
          System.out.printf(
              "    arr[mid]=2 -> swap(mid=%d, high=%d), mid stays: %s%n",
              mid, high, Arrays.toString(arr));
          high--;
        }
      }
    }
  }

  private static void swap(int[] arr, int i, int j) {
    int tmp = arr[i];
    arr[i] = arr[j];
    arr[j] = tmp;
  }

  private static boolean isSorted(int[] arr) {
    for (int i = 1; i < arr.length; i++) {
      if (arr[i] < arr[i - 1]) {
        return false;
      }
    }
    return true;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Dutch National Flag (sort 0/1/2 in one pass, O(n) time O(1) space) ===");

    int[] flag = {2, 0, 2, 1, 1, 0, 2, 1, 0};
    sortThreeValues(flag);
    System.out.println("  result = " + Arrays.toString(flag) + " sorted=" + isSorted(flag));
    System.out.println();

    int[] alreadySorted = {0, 0, 1, 1, 2, 2};
    sortThreeValues(alreadySorted);
    System.out.println("  edge already-sorted = " + Arrays.toString(alreadySorted));
    System.out.println();

    int[] reversed = {2, 2, 1, 1, 0, 0};
    sortThreeValues(reversed);
    System.out.println("  edge reversed = " + Arrays.toString(reversed));
    System.out.println();

    int[] single = {1};
    sortThreeValues(single);
    System.out.println("  edge single = " + Arrays.toString(single));
  }
}
