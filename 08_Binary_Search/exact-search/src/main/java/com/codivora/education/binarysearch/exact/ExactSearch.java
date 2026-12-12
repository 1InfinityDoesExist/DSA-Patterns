package com.codivora.education.binarysearch.exact;

import java.util.Arrays;

public final class ExactSearch {

  private ExactSearch() {}

  static int search(int[] a, int target) {
    int lo = 0;
    int hi = a.length - 1;
    int probes = 0;
    while (lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      probes++;
      System.out.printf(
          "    probe %d: lo=%d hi=%d mid=%d a[mid]=%d%n", probes, lo, hi, mid, a[mid]);
      if (a[mid] == target) {
        System.out.printf("      a[mid] == %d -> FOUND at index %d%n", target, mid);
        return mid;
      }
      if (a[mid] < target) {
        System.out.printf("      a[mid] < %d -> discard left, lo = %d%n", target, mid + 1);
        lo = mid + 1;
      } else {
        System.out.printf("      a[mid] > %d -> discard right, hi = %d%n", target, mid - 1);
        hi = mid - 1;
      }
    }
    System.out.printf("      range empty -> NOT FOUND (%d probes)%n", probes);
    return -1;
  }

  static void run(int[] a, int target) {
    System.out.printf("  search %d in %s%n", target, Arrays.toString(a));
    int index = search(a, target);
    System.out.println("  result index = " + index);
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Exact binary search: inclusive range, mid +/- 1 (O(log n)) ===");
    System.out.println(
        "  invariant: if target exists it is inside [lo, hi]; every step shrinks it.");
    System.out.println("  safe mid = lo + (hi - lo) / 2 avoids integer overflow.");
    System.out.println();

    int[] a = {1, 3, 4, 6, 9, 11};
    run(a, 6);
    run(a, 1);
    run(a, 11);
    run(a, 7);
    run(new int[] {}, 5);
    run(new int[] {42}, 42);
  }
}
