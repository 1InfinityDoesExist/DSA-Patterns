package com.codivora.education.binarysearch.peak;

import java.util.Arrays;

public final class PeakElement {

  private PeakElement() {}

  static int findPeak(int[] a) {
    int lo = 0;
    int hi = a.length - 1;
    while (lo < hi) {
      int mid = lo + (hi - lo) / 2;
      if (a[mid] < a[mid + 1]) {
        System.out.printf(
            "    a[%d]=%d < a[%d]=%d -> uphill, peak is RIGHT, lo=%d%n",
            mid, a[mid], mid + 1, a[mid + 1], mid + 1);
        lo = mid + 1;
      } else {
        System.out.printf(
            "    a[%d]=%d >= a[%d]=%d -> downhill, peak at mid or LEFT, hi=%d%n",
            mid, a[mid], mid + 1, a[mid + 1], mid);
        hi = mid;
      }
    }
    return lo;
  }

  static void run(int[] a) {
    System.out.printf("  findPeak in %s%n", Arrays.toString(a));
    int index = findPeak(a);
    System.out.printf("  peak index = %d (value %d)%n", index, a[index]);
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Peak element (LC 162): local order is enough, no target compare ===");
    System.out.println("  treat off-ends as -infinity, so a peak always exists.");
    System.out.println(
        "  read the slope a[mid] vs a[mid+1]: uphill -> go right, downhill -> keep left.");
    System.out.println();

    run(new int[] {1, 2, 1, 3, 5, 6, 4});
    run(new int[] {1, 2, 3, 1});
    run(new int[] {1});
    run(new int[] {1, 2});
    run(new int[] {5, 4, 3, 2, 1});
  }
}
