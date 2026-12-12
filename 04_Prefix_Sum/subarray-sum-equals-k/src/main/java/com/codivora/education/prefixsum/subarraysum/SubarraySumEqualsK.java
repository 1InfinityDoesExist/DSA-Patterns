package com.codivora.education.prefixsum.subarraysum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class SubarraySumEqualsK {

  private SubarraySumEqualsK() {}

  static int countSubarrays(int[] nums, int k) {
    Map<Integer, Integer> prefixCounts = new HashMap<>();
    prefixCounts.put(0, 1);
    int running = 0;
    int count = 0;
    for (int i = 0; i < nums.length; i++) {
      running += nums[i];
      int needed = running - k;
      int found = prefixCounts.getOrDefault(needed, 0);
      count += found;
      System.out.printf(
          "    i=%d val=%d running=%d need(%d) seen %d times -> count=%d%n",
          i, nums[i], running, needed, found, count);
      prefixCounts.merge(running, 1, Integer::sum);
    }
    return count;
  }

  public static void main(String[] args) {
    System.out.println("=== Subarray Sum Equals K: prefix sum + HashMap (O(n)) ===");

    int[] nums = {1, 1, 1};
    int k = 2;
    System.out.println("  " + Arrays.toString(nums) + " k=" + k);
    System.out.println("  count = " + countSubarrays(nums, k));
    System.out.println();

    int[] mixed = {1, 2, 3, -3, 1, 1, 1, 4, 2, -3};
    System.out.println("  " + Arrays.toString(mixed) + " k=3");
    System.out.println("  count = " + countSubarrays(mixed, 3));
    System.out.println();

    int[] negatives = {-1, -1, 1};
    System.out.println(
        "  edge negatives "
            + Arrays.toString(negatives)
            + " k=0 count = "
            + countSubarrays(negatives, 0));
    int[] none = {1, 2, 3};
    System.out.println("  edge no subarray k=7 count = " + countSubarrays(none, 7));
  }
}
