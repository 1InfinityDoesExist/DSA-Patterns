package com.codivora.education.dp.fib;

import java.util.Arrays;

public final class Fibonacci {

  private Fibonacci() {}

  static long naive(int n) {
    if (n < 2) {
      return n;
    }
    return naive(n - 1) + naive(n - 2);
  }

  static long memo(int n) {
    long[] cache = new long[n + 1];
    Arrays.fill(cache, -1);
    return memoSolve(n, cache);
  }

  private static long memoSolve(int n, long[] cache) {
    if (n < 2) {
      return n;
    }
    if (cache[n] != -1) {
      return cache[n];
    }
    cache[n] = memoSolve(n - 1, cache) + memoSolve(n - 2, cache);
    return cache[n];
  }

  static long tabulation(int n) {
    if (n < 2) {
      return n;
    }
    long[] dp = new long[n + 1];
    dp[0] = 0;
    dp[1] = 1;
    for (int i = 2; i <= n; i++) {
      dp[i] = dp[i - 1] + dp[i - 2];
    }
    return dp[n];
  }

  static long spaceOptimized(int n) {
    if (n < 2) {
      return n;
    }
    long prev2 = 0;
    long prev1 = 1;
    for (int i = 2; i <= n; i++) {
      long current = prev1 + prev2;
      prev2 = prev1;
      prev1 = current;
    }
    return prev1;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Fibonacci: one recurrence, four ways (naive -> memo -> table -> 2 vars) ===");
    System.out.println("  f(n) = f(n-1) + f(n-2), base f(0)=0 f(1)=1");
    System.out.println();

    System.out.println("  naive recursion recomputes repeated subtrees -> O(2^n):");
    for (int n = 0; n <= 10; n++) {
      System.out.print(naive(n) + (n < 10 ? " " : "\n"));
    }
    System.out.println();

    System.out.println("  memo (top-down cache) each of n states computed once -> O(n):");
    System.out.println("    f(50) = " + memo(50));
    System.out.println("  tabulation (bottom-up table) same numbers, no recursion:");
    System.out.println("    f(50) = " + tabulation(50));
    System.out.println("  space-optimized (two rolling variables) O(1) space:");
    System.out.println("    f(50) = " + spaceOptimized(50));
    System.out.println("    f(90) = " + spaceOptimized(90));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    f(0) = " + spaceOptimized(0));
    System.out.println("    f(1) = " + spaceOptimized(1));
    System.out.println(
        "    all four agree on f(20)? "
            + (naive(20) == memo(20)
                && memo(20) == tabulation(20)
                && tabulation(20) == spaceOptimized(20)));
  }
}
