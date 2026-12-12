package com.codivora.education.prefixsum.divisible;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class SubarraysDivisibleByK {

  private SubarraysDivisibleByK() {}

  static int countDivisible(int[] nums, int k) {
    Map<Integer, Integer> remainderCounts = new HashMap<>();
    remainderCounts.put(0, 1);
    int running = 0;
    int count = 0;
    for (int i = 0; i < nums.length; i++) {
      running += nums[i];
      int remainder = ((running % k) + k) % k;
      int seen = remainderCounts.getOrDefault(remainder, 0);
      count += seen;
      System.out.printf(
          "    i=%d val=%d running=%d remainder=%d seen %d -> count=%d%n",
          i, nums[i], running, remainder, seen, count);
      remainderCounts.merge(remainder, 1, Integer::sum);
    }
    return count;
  }

  public static void main(String[] args) {
    System.out.println("=== Subarrays Divisible By K: prefix remainder + count map (O(n)) ===");
    System.out.println("  (normalize negatives with ((r % k) + k) % k)");
    System.out.println();

    int[] nums = {4, 5, 0, -2, -3, 1};
    int k = 5;
    System.out.println("  " + Arrays.toString(nums) + " k=" + k);
    System.out.println("  count = " + countDivisible(nums, k));
    System.out.println();

    int[] positives = {2, 3, 1, 4, 2};
    System.out.println(
        "  " + Arrays.toString(positives) + " k=3 count = " + countDivisible(positives, 3));
    System.out.println();

    int[] single = {5};
    System.out.println("  edge single divisible k=5 count = " + countDivisible(single, 5));
  }
}
