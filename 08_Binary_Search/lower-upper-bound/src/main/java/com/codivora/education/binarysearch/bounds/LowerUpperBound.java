package com.codivora.education.binarysearch.bounds;

import java.util.Arrays;

public final class LowerUpperBound {

  private LowerUpperBound() {}

  static int lowerBound(int[] a, int target) {
    int lo = 0;
    int hi = a.length;
    while (lo < hi) {
      int mid = lo + (hi - lo) / 2;
      if (a[mid] >= target) {
        hi = mid;
      } else {
        lo = mid + 1;
      }
    }
    return lo;
  }

  static int upperBound(int[] a, int target) {
    int lo = 0;
    int hi = a.length;
    while (lo < hi) {
      int mid = lo + (hi - lo) / 2;
      if (a[mid] > target) {
        hi = mid;
      } else {
        lo = mid + 1;
      }
    }
    return lo;
  }

  static int count(int[] a, int target) {
    return upperBound(a, target) - lowerBound(a, target);
  }

  static void run(int[] a, int target) {
    int lb = lowerBound(a, target);
    int ub = upperBound(a, target);
    System.out.printf("  target %d in %s%n", target, Arrays.toString(a));
    System.out.printf("    lowerBound (first index >= %d) = %d%n", target, lb);
    System.out.printf("    upperBound (first index >  %d) = %d%n", target, ub);
    System.out.printf("    count = upper - lower = %d%n", count(a, target));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println(
        "=== lower_bound / upper_bound: half-open [lo, hi), keep mid on true side ===");
    System.out.println("  true side keeps mid (hi = mid); false side steps past (lo = mid + 1).");
    System.out.println("  lowerBound: first a[i] >= t.  upperBound: first a[i] > t.");
    System.out.println();

    int[] a = {2, 4, 4, 4, 7, 9};
    run(a, 4);
    run(a, 7);
    run(a, 5);
    run(a, 1);
    run(a, 10);
  }
}
