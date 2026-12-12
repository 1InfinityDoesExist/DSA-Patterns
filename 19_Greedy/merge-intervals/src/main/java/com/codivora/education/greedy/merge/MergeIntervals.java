package com.codivora.education.greedy.merge;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class MergeIntervals {

  private MergeIntervals() {}

  static int[][] merge(int[][] intervals) {
    if (intervals.length == 0) {
      return new int[0][0];
    }
    int[][] sorted = intervals.clone();
    Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
    List<int[]> merged = new ArrayList<>();
    int[] current = sorted[0].clone();
    for (int i = 1; i < sorted.length; i++) {
      if (sorted[i][0] <= current[1]) {
        current[1] = Math.max(current[1], sorted[i][1]);
      } else {
        merged.add(current);
        current = sorted[i].clone();
      }
    }
    merged.add(current);
    return merged.toArray(new int[0][]);
  }

  private static String show(int[][] intervals) {
    StringBuilder sb = new StringBuilder("[");
    for (int i = 0; i < intervals.length; i++) {
      sb.append(Arrays.toString(intervals[i]));
      if (i < intervals.length - 1) {
        sb.append(", ");
      }
    }
    return sb.append("]").toString();
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Merge Intervals (LC 56): sort by START, then sweep and fuse overlaps ===");
    System.out.println(
        "  greedy: keep one running interval, extend its end when the next one overlaps");
    System.out.println();

    int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
    System.out.println("  input  = " + show(intervals));
    System.out.println("  merged = " + show(merge(intervals)) + "  ([1,3]+[2,6] fuse to [1,6])");
    System.out.println();

    int[][] chained = {{1, 4}, {4, 5}};
    System.out.println("  touching [1,4],[4,5] -> " + show(merge(chained)) + "  (adjacent merge)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    empty                 -> " + show(merge(new int[0][0])));
    System.out.println("    single [5,7]          -> " + show(merge(new int[][] {{5, 7}})));
    System.out.println(
        "    fully nested [1,10],[2,3] -> " + show(merge(new int[][] {{1, 10}, {2, 3}})));
    System.out.println(
        "    unsorted input [4,7],[1,3],[2,5] -> "
            + show(merge(new int[][] {{4, 7}, {1, 3}, {2, 5}})));
  }
}
