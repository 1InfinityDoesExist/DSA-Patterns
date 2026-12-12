package com.codivora.education.greedy.scheduling;

import java.util.Arrays;

public final class IntervalScheduling {

  private IntervalScheduling() {}

  static int maxNonOverlapping(int[][] intervals) {
    if (intervals.length == 0) {
      return 0;
    }
    int[][] sorted = intervals.clone();
    Arrays.sort(sorted, (a, b) -> Integer.compare(a[1], b[1]));
    int count = 0;
    int lastEnd = Integer.MIN_VALUE;
    for (int[] interval : sorted) {
      if (interval[0] >= lastEnd) {
        count++;
        lastEnd = interval[1];
      }
    }
    return count;
  }

  static int countBySortByStart(int[][] intervals) {
    if (intervals.length == 0) {
      return 0;
    }
    int[][] sorted = intervals.clone();
    Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
    int count = 0;
    int lastEnd = Integer.MIN_VALUE;
    for (int[] interval : sorted) {
      if (interval[0] >= lastEnd) {
        count++;
        lastEnd = interval[1];
      }
    }
    return count;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Interval Scheduling: max non-overlapping meetings, sort by END time ===");
    System.out.println("  greedy choice: always take the earliest-ending compatible meeting");
    System.out.println(
        "  why safe (exchange argument): finishing earliest leaves the most room after it");
    System.out.println();

    int[][] meetings = {{1, 10}, {2, 3}, {4, 5}, {6, 7}};
    System.out.println("  meetings A(1,10) B(2,3) C(4,5) D(6,7)");
    System.out.println();

    System.out.println("  TEMPTING BUT WRONG - sort by START:");
    System.out.println(
        "    take A(1,10) first, it blocks B,C,D -> count " + countBySortByStart(meetings));
    System.out.println();

    System.out.println("  RIGHT - sort by END: B(3) C(5) D(7) A(10)");
    System.out.println(
        "    take B, C (4>=3), D (6>=5), skip A (1<7) -> count " + maxNonOverlapping(meetings));
    System.out.println();

    System.out.println("  same skeleton, sibling problems:");
    System.out.println(
        "    min intervals to remove (LC 435) = n - kept = "
            + (meetings.length - maxNonOverlapping(meetings)));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    no meetings          -> " + maxNonOverlapping(new int[0][0]));
    System.out.println(
        "    touching [1,2],[2,3] -> "
            + maxNonOverlapping(new int[][] {{1, 2}, {2, 3}})
            + "  (end==start is compatible)");
    System.out.println(
        "    all identical        -> " + maxNonOverlapping(new int[][] {{1, 4}, {1, 4}, {1, 4}}));
  }
}
