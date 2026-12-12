package com.codivora.education.dp.stairs;

import java.util.Arrays;

public final class ClimbingStairs {

  private ClimbingStairs() {}

  static long memo(int n) {
    long[] cache = new long[n + 1];
    Arrays.fill(cache, -1);
    return memoSolve(n, cache);
  }

  private static long memoSolve(int n, long[] cache) {
    if (n <= 1) {
      return 1;
    }
    if (cache[n] != -1) {
      return cache[n];
    }
    cache[n] = memoSolve(n - 1, cache) + memoSolve(n - 2, cache);
    return cache[n];
  }

  static long tabulation(int n) {
    long[] dp = new long[n + 1];
    dp[0] = 1;
    dp[1] = 1;
    for (int i = 2; i <= n; i++) {
      dp[i] = dp[i - 1] + dp[i - 2];
    }
    return dp[n];
  }

  static long spaceOptimized(int n) {
    long prev2 = 1;
    long prev1 = 1;
    for (int i = 2; i <= n; i++) {
      long current = prev1 + prev2;
      prev2 = prev1;
      prev1 = current;
    }
    return prev1;
  }

  public static void main(String[] args) {
    System.out.println("=== Climbing Stairs (LC 70): take 1 or 2 steps, count the ways ===");
    System.out.println("  STATE dp[i]=ways to reach step i, LAST move was 1 or 2 steps");
    System.out.println("  RECURRENCE dp[i]=dp[i-1]+dp[i-2], BASE dp[0]=dp[1]=1");
    System.out.println();

    System.out.println("  ways for n = 1..8 (Fibonacci in a costume):");
    for (int n = 1; n <= 8; n++) {
      System.out.println("    n=" + n + " -> " + spaceOptimized(n));
    }
    System.out.println();

    System.out.println("  three implementations agree on n=5:");
    System.out.println(
        "    memo=" + memo(5) + " table=" + tabulation(5) + " twoVars=" + spaceOptimized(5));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    n=0 (already at top) -> " + spaceOptimized(0));
    System.out.println("    n=1                  -> " + spaceOptimized(1));
    System.out.println("    n=45                 -> " + spaceOptimized(45));
  }
}
