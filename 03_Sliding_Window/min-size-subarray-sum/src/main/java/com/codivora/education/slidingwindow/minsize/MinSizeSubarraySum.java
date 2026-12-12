package com.codivora.education.slidingwindow.minsize;

import java.util.Arrays;

public final class MinSizeSubarraySum {

  private MinSizeSubarraySum() {}

  static int minSubArrayLen(int target, int[] nums) {
    int left = 0;
    int sum = 0;
    int best = Integer.MAX_VALUE;
    for (int right = 0; right < nums.length; right++) {
      sum += nums[right];
      while (sum >= target) {
        int length = right - left + 1;
        if (length < best) {
          best = length;
        }
        System.out.printf(
            "    window [%d..%d] sum=%d >= %d -> shrink, best=%d%n",
            left, right, sum, target, best);
        sum -= nums[left];
        left++;
      }
    }
    return best == Integer.MAX_VALUE ? 0 : best;
  }

  public static void main(String[] args) {
    System.out.println("=== Minimum Size Subarray Sum >= target (shrink is a WHILE, O(n)) ===");

    int[] nums = {2, 3, 1, 2, 4, 3};
    int target = 7;
    System.out.println("  nums = " + Arrays.toString(nums) + " target=" + target);
    System.out.println("  min length = " + minSubArrayLen(target, nums));
    System.out.println();

    int[] single = {1, 1, 1, 1, 7};
    System.out.println(
        "  single element reaches target: min length = " + minSubArrayLen(7, single));
    System.out.println();

    int[] unreachable = {1, 1, 1};
    System.out.println("  edge unreachable target returns 0: " + minSubArrayLen(100, unreachable));
    System.out.println(
        "  note: this window needs non-negative values; negatives break the "
            + "monotonic shrink and require prefix sums instead.");
  }
}
