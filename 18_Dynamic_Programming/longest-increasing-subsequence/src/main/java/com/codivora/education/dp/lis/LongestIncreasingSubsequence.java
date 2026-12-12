package com.codivora.education.dp.lis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class LongestIncreasingSubsequence {

  private LongestIncreasingSubsequence() {}

  static int quadraticDp(int[] nums) {
    int n = nums.length;
    if (n == 0) {
      return 0;
    }
    int[] dp = new int[n];
    Arrays.fill(dp, 1);
    int best = 1;
    for (int i = 1; i < n; i++) {
      for (int j = 0; j < i; j++) {
        if (nums[j] < nums[i]) {
          dp[i] = Math.max(dp[i], dp[j] + 1);
        }
      }
      best = Math.max(best, dp[i]);
    }
    return best;
  }

  static int patienceNlogn(int[] nums) {
    List<Integer> tails = new ArrayList<>();
    for (int value : nums) {
      int lo = 0;
      int hi = tails.size();
      while (lo < hi) {
        int mid = (lo + hi) >>> 1;
        if (tails.get(mid) < value) {
          lo = mid + 1;
        } else {
          hi = mid;
        }
      }
      if (lo == tails.size()) {
        tails.add(value);
      } else {
        tails.set(lo, value);
      }
    }
    return tails.size();
  }

  public static void main(String[] args) {
    System.out.println("=== Longest Increasing Subsequence (LC 300): gaps allowed ===");
    int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
    System.out.println("  nums = " + Arrays.toString(nums));
    System.out.println();

    System.out.println("  WAY A O(n^2) DP: dp[i]=1+max(dp[j] for j<i, nums[j]<nums[i])");
    int n = nums.length;
    int[] dp = new int[n];
    Arrays.fill(dp, 1);
    for (int i = 1; i < n; i++) {
      for (int j = 0; j < i; j++) {
        if (nums[j] < nums[i]) {
          dp[i] = Math.max(dp[i], dp[j] + 1);
        }
      }
    }
    System.out.println("    dp = " + Arrays.toString(dp));
    System.out.println("    length = " + quadraticDp(nums) + "  (e.g. 2,5,7,101 or 2,3,7,18)");
    System.out.println();

    System.out.println("  WAY B O(n log n) patience: keep tails[], binary-search & replace");
    System.out.println("    length = " + patienceNlogn(nums));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    empty []              -> " + quadraticDp(new int[0]));
    System.out.println("    strictly decreasing   -> " + patienceNlogn(new int[] {5, 4, 3, 2, 1}));
    System.out.println("    all equal [7,7,7]     -> " + patienceNlogn(new int[] {7, 7, 7}));
    System.out.println("    both agree on sample? " + (quadraticDp(nums) == patienceNlogn(nums)));
  }
}
