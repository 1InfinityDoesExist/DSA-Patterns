package com.codivora.education.dp.robber;

import java.util.Arrays;

public final class HouseRobber {

  private HouseRobber() {}

  static int memo(int[] houses) {
    int[] cache = new int[houses.length];
    Arrays.fill(cache, -1);
    return memoSolve(houses, houses.length - 1, cache);
  }

  private static int memoSolve(int[] houses, int i, int[] cache) {
    if (i < 0) {
      return 0;
    }
    if (cache[i] != -1) {
      return cache[i];
    }
    int skip = memoSolve(houses, i - 1, cache);
    int take = houses[i] + memoSolve(houses, i - 2, cache);
    cache[i] = Math.max(skip, take);
    return cache[i];
  }

  static int tabulation(int[] houses) {
    int n = houses.length;
    if (n == 0) {
      return 0;
    }
    int[] dp = new int[n];
    dp[0] = houses[0];
    for (int i = 1; i < n; i++) {
      int take = houses[i] + (i >= 2 ? dp[i - 2] : 0);
      dp[i] = Math.max(dp[i - 1], take);
    }
    return dp[n - 1];
  }

  static int spaceOptimized(int[] houses) {
    int prev2 = 0;
    int prev1 = 0;
    for (int loot : houses) {
      int current = Math.max(prev1, prev2 + loot);
      prev2 = prev1;
      prev1 = current;
    }
    return prev1;
  }

  public static void main(String[] args) {
    System.out.println("=== House Robber (LC 198): rob non-adjacent houses, maximize loot ===");
    System.out.println("  STATE dp[i]=max loot from first i+1 houses");
    System.out.println("  LAST decision at house i: SKIP dp[i-1] or TAKE dp[i-2]+a[i]");
    System.out.println();

    int[] houses = {2, 7, 9, 3, 1};
    System.out.println("  houses = " + Arrays.toString(houses));
    int prev2 = 0;
    int prev1 = 0;
    for (int i = 0; i < houses.length; i++) {
      int current = Math.max(prev1, prev2 + houses[i]);
      System.out.println(
          "    dp["
              + i
              + "] = max(skip "
              + prev1
              + ", take "
              + (prev2 + houses[i])
              + ") = "
              + current);
      prev2 = prev1;
      prev1 = current;
    }
    System.out.println("  answer = " + prev1 + "  (rob houses 2, 9, 1)");
    System.out.println();

    System.out.println(
        "  three implementations agree: memo="
            + memo(houses)
            + " table="
            + tabulation(houses)
            + " twoVars="
            + spaceOptimized(houses));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    empty street []      -> " + spaceOptimized(new int[0]));
    System.out.println("    single house [5]     -> " + spaceOptimized(new int[] {5}));
    System.out.println(
        "    naive alternate fails on [2,1,1,2]: greedy every-other = "
            + (2 + 1)
            + ", DP = "
            + spaceOptimized(new int[] {2, 1, 1, 2}));
  }
}
