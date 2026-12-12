package com.codivora.education.greedy.proof;

import java.util.Arrays;
import java.util.Random;

public final class ExchangeArgument {

  private ExchangeArgument() {}

  static int greedyScheduling(int[][] intervals) {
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

  static int bruteForceScheduling(int[][] intervals) {
    int n = intervals.length;
    int best = 0;
    for (int mask = 0; mask < (1 << n); mask++) {
      if (isCompatible(intervals, mask)) {
        best = Math.max(best, Integer.bitCount(mask));
      }
    }
    return best;
  }

  private static boolean isCompatible(int[][] intervals, int mask) {
    int[][] chosen = new int[Integer.bitCount(mask)][];
    int index = 0;
    for (int i = 0; i < intervals.length; i++) {
      if ((mask & (1 << i)) != 0) {
        chosen[index++] = intervals[i];
      }
    }
    Arrays.sort(chosen, (a, b) -> Integer.compare(a[0], b[0]));
    for (int i = 1; i < chosen.length; i++) {
      if (chosen[i][0] < chosen[i - 1][1]) {
        return false;
      }
    }
    return true;
  }

  static int greedyKnapsackByRatio(int[] value, int[] weight, int capacity) {
    Integer[] order = new Integer[value.length];
    for (int i = 0; i < order.length; i++) {
      order[i] = i;
    }
    Arrays.sort(
        order,
        (a, b) -> Double.compare((double) value[b] / weight[b], (double) value[a] / weight[a]));
    int total = 0;
    int remaining = capacity;
    for (int i : order) {
      if (weight[i] <= remaining) {
        remaining -= weight[i];
        total += value[i];
      }
    }
    return total;
  }

  static int bruteForceKnapsack(int[] value, int[] weight, int capacity) {
    int n = value.length;
    int best = 0;
    for (int mask = 0; mask < (1 << n); mask++) {
      int w = 0;
      int v = 0;
      for (int i = 0; i < n; i++) {
        if ((mask & (1 << i)) != 0) {
          w += weight[i];
          v += value[i];
        }
      }
      if (w <= capacity) {
        best = Math.max(best, v);
      }
    }
    return best;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Exchange Argument: when the local choice is provably safe, and when it is not ===");
    System.out.println();

    System.out.println(
        "  PART 1 - interval scheduling greedy matches brute-force optimal every time");
    System.out.println(
        "  (empirical evidence of the exchange argument: earliest-end can always be");
    System.out.println("   swapped into an optimal schedule without losing anything)");
    Random random = new Random(42);
    int trials = 20000;
    int mismatches = 0;
    for (int t = 0; t < trials; t++) {
      int n = 1 + random.nextInt(8);
      int[][] intervals = new int[n][2];
      for (int i = 0; i < n; i++) {
        int start = random.nextInt(20);
        int end = start + 1 + random.nextInt(10);
        intervals[i] = new int[] {start, end};
      }
      if (greedyScheduling(intervals) != bruteForceScheduling(intervals)) {
        mismatches++;
      }
    }
    System.out.println(
        "    " + trials + " random cases, greedy != optimal in " + mismatches + " of them");
    System.out.println();

    System.out.println("  PART 2 - WHERE GREEDY FAILS: 0/1 knapsack by ratio");
    int[] value = {60, 100, 120};
    int[] weight = {10, 20, 30};
    int capacity = 50;
    System.out.println("    items A(60,10) B(100,20) C(120,30), capacity 50");
    System.out.println(
        "    greedy by ratio: A + B fit (weight 30), C (30) will not fit remaining 20");
    System.out.println(
        "      greedy value  = " + greedyKnapsackByRatio(value, weight, capacity) + "  (WRONG)");
    System.out.println(
        "      optimal value = "
            + bruteForceKnapsack(value, weight, capacity)
            + "  (B + C, weight exactly 50)");
    System.out.println(
        "    all-or-nothing breaks the greedy-choice property -> use DP (chapter 18)");
    System.out.println();

    System.out.println("  the decision test: (1) can I state an exchange argument in one breath?");
    System.out.println(
        "  (2) did I hunt for a small counterexample and fail? both yes -> greedy, else -> DP");
  }
}
