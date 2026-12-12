package com.codivora.education.arrays.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class MergeIntervals {

  private MergeIntervals() {}

  static int[][] merge(int[][] intervals) {
    if (intervals.length == 0) {
      return new int[0][];
    }
    Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
    System.out.println("  sorted by start: " + toText(intervals));
    List<int[]> merged = new ArrayList<>();
    merged.add(intervals[0].clone());
    for (int i = 1; i < intervals.length; i++) {
      int[] last = merged.get(merged.size() - 1);
      int[] curr = intervals[i];
      if (curr[0] <= last[1]) {
        last[1] = Math.max(last[1], curr[1]);
        System.out.printf(
            "    [%d,%d] overlaps -> extend to [%d,%d]%n", curr[0], curr[1], last[0], last[1]);
      } else {
        merged.add(curr.clone());
        System.out.printf("    [%d,%d] disjoint -> push new%n", curr[0], curr[1]);
      }
    }
    return merged.toArray(new int[0][]);
  }

  static int[][] insert(int[][] intervals, int[] newInterval) {
    List<int[]> result = new ArrayList<>();
    int i = 0;
    int n = intervals.length;
    while (i < n && intervals[i][1] < newInterval[0]) {
      result.add(intervals[i++]);
    }
    int start = newInterval[0];
    int end = newInterval[1];
    while (i < n && intervals[i][0] <= end) {
      start = Math.min(start, intervals[i][0]);
      end = Math.max(end, intervals[i][1]);
      i++;
    }
    result.add(new int[] {start, end});
    while (i < n) {
      result.add(intervals[i++]);
    }
    return result.toArray(new int[0][]);
  }

  private static String toText(int[][] intervals) {
    StringBuilder sb = new StringBuilder();
    for (int[] interval : intervals) {
      sb.append('[').append(interval[0]).append(',').append(interval[1]).append("] ");
    }
    return sb.toString().trim();
  }

  public static void main(String[] args) {
    System.out.println("=== Merge Intervals: sort by start, then sweep once (O(n log n)) ===");

    int[][] intervals = {{1, 3}, {8, 10}, {2, 6}, {15, 18}};
    System.out.println("  input = " + toText(intervals));
    int[][] merged = merge(intervals);
    System.out.println("  merged = " + toText(merged));
    System.out.println();

    int[][] insertBase = {{1, 3}, {6, 9}};
    int[][] inserted = insert(insertBase, new int[] {2, 5});
    System.out.println("  insert [2,5] into " + toText(insertBase) + " = " + toText(inserted));
    System.out.println();

    int[][] touching = {{1, 4}, {4, 5}};
    System.out.println("  edge touching endpoints = " + toText(merge(touching)));
    int[][] nested = {{1, 10}, {2, 3}, {4, 5}};
    System.out.println("  edge nested = " + toText(merge(nested)));
  }
}
