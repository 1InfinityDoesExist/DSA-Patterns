package com.codivora.education.dp.partition;

import java.util.Arrays;

public final class PartitionEqualSubset {

  private PartitionEqualSubset() {}

  static boolean canPartition(int[] nums) {
    int sum = 0;
    for (int value : nums) {
      sum += value;
    }
    if ((sum & 1) == 1) {
      return false;
    }
    int target = sum / 2;
    boolean[] dp = new boolean[target + 1];
    dp[0] = true;
    for (int value : nums) {
      for (int cap = target; cap >= value; cap--) {
        dp[cap] = dp[cap] || dp[cap - value];
      }
    }
    return dp[target];
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Partition Equal Subset Sum (LC 416): subset-sum = knapsack in disguise ===");
    System.out.println("  reachable-sum DP: dp[cap]=true if some subset sums to cap");
    System.out.println("  0/1 rule: capacity loop BACKWARD so each number is used once");
    System.out.println();

    int[] nums = {1, 5, 11, 5};
    int sum = Arrays.stream(nums).sum();
    int target = sum / 2;
    System.out.println(
        "  nums = " + Arrays.toString(nums) + "  total=" + sum + "  target=" + target);
    boolean[] dp = new boolean[target + 1];
    dp[0] = true;
    for (int value : nums) {
      for (int cap = target; cap >= value; cap--) {
        dp[cap] = dp[cap] || dp[cap - value];
      }
      System.out.println("    after " + value + ": " + Arrays.toString(dp));
    }
    System.out.println("  can partition? " + dp[target] + "  ({1,5,5} and {11})");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    odd total [1,2,5]     -> " + canPartition(new int[] {1, 2, 5}));
    System.out.println("    [1,2,3,5] (sum 11 odd)-> " + canPartition(new int[] {1, 2, 3, 5}));
    System.out.println("    [1,1]                 -> " + canPartition(new int[] {1, 1}));
    System.out.println("    single [2]            -> " + canPartition(new int[] {2}));
  }
}
