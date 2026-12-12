package com.codivora.education.binarysearch.rotated;

import java.util.Arrays;

public final class RotatedArray {

  private RotatedArray() {}

  static int search(int[] a, int target) {
    int lo = 0;
    int hi = a.length - 1;
    while (lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      System.out.printf("    lo=%d hi=%d mid=%d a[mid]=%d%n", lo, hi, mid, a[mid]);
      if (a[mid] == target) {
        return mid;
      }
      if (a[lo] <= a[mid]) {
        System.out.printf("      left half [%d..%d] is SORTED%n", a[lo], a[mid]);
        if (a[lo] <= target && target < a[mid]) {
          hi = mid - 1;
        } else {
          lo = mid + 1;
        }
      } else {
        System.out.printf("      right half [%d..%d] is SORTED%n", a[mid], a[hi]);
        if (a[mid] < target && target <= a[hi]) {
          lo = mid + 1;
        } else {
          hi = mid - 1;
        }
      }
    }
    return -1;
  }

  static int findMin(int[] a) {
    int lo = 0;
    int hi = a.length - 1;
    while (lo < hi) {
      int mid = lo + (hi - lo) / 2;
      if (a[mid] > a[hi]) {
        System.out.printf(
            "    a[mid]=%d > a[hi]=%d -> drop is RIGHT, lo=%d%n", a[mid], a[hi], mid + 1);
        lo = mid + 1;
      } else {
        System.out.printf(
            "    a[mid]=%d <= a[hi]=%d -> min at mid or left, hi=%d%n", a[mid], a[hi], mid);
        hi = mid;
      }
    }
    return a[lo];
  }

  static void runSearch(int[] a, int target) {
    System.out.printf("  search %d in %s%n", target, Arrays.toString(a));
    System.out.println("  result index = " + search(a, target));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Rotated sorted array (LC 33 + LC 153) ===");
    System.out.println("  key fact: cut anywhere, at least ONE half is still perfectly sorted.");
    System.out.println(
        "  compare a[lo] with a[mid] to find the sorted half, then range-check target.");
    System.out.println();

    int[] a = {4, 5, 6, 7, 0, 1, 2};
    runSearch(a, 0);
    runSearch(a, 3);
    runSearch(a, 6);

    System.out.println("  findMin (compare a[mid] with a[hi], never a target):");
    System.out.printf("  min of %s = %d%n", Arrays.toString(a), findMin(a));
    System.out.println();
    System.out.printf(
        "  min of %s = %d%n",
        Arrays.toString(new int[] {3, 4, 5, 1, 2}), findMin(new int[] {3, 4, 5, 1, 2}));
    System.out.printf(
        "  min of %s = %d%n", Arrays.toString(new int[] {1, 2, 3}), findMin(new int[] {1, 2, 3}));
  }
}
