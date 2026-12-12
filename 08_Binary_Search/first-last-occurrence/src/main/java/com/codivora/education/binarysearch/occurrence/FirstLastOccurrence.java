package com.codivora.education.binarysearch.occurrence;

import java.util.Arrays;

public final class FirstLastOccurrence {

  private FirstLastOccurrence() {}

  static int firstOccurrence(int[] a, int target) {
    int lo = 0;
    int hi = a.length - 1;
    int ans = -1;
    while (lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      if (a[mid] == target) {
        ans = mid;
        System.out.printf("    match at %d -> record, keep going LEFT (hi = %d)%n", mid, mid - 1);
        hi = mid - 1;
      } else if (a[mid] < target) {
        lo = mid + 1;
      } else {
        hi = mid - 1;
      }
    }
    return ans;
  }

  static int lastOccurrence(int[] a, int target) {
    int lo = 0;
    int hi = a.length - 1;
    int ans = -1;
    while (lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      if (a[mid] == target) {
        ans = mid;
        System.out.printf("    match at %d -> record, keep going RIGHT (lo = %d)%n", mid, mid + 1);
        lo = mid + 1;
      } else if (a[mid] < target) {
        lo = mid + 1;
      } else {
        hi = mid - 1;
      }
    }
    return ans;
  }

  static int[] searchRange(int[] a, int target) {
    return new int[] {firstOccurrence(a, target), lastOccurrence(a, target)};
  }

  static void run(int[] a, int target) {
    System.out.printf("  target %d in %s%n", target, Arrays.toString(a));
    int[] range = searchRange(a, target);
    System.out.printf("    searchRange = [%d, %d]%n", range[0], range[1]);
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println(
        "=== First & last occurrence (LC 34): a match is a candidate, not an exit ===");
    System.out.println(
        "  first: on match record and push hi left.  last: on match record and push lo right.");
    System.out.println();

    int[] a = {5, 7, 7, 8, 8, 8, 10};
    run(a, 8);
    run(a, 7);
    run(a, 6);
    run(new int[] {1, 1, 1, 1}, 1);
    run(new int[] {}, 0);
  }
}
