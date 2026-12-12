package com.codivora.education.dp.coins;

import java.util.Arrays;

public final class CoinChange {

  private CoinChange() {}

  static int memo(int[] coins, int amount) {
    int[] cache = new int[amount + 1];
    Arrays.fill(cache, Integer.MIN_VALUE);
    int result = memoSolve(coins, amount, cache);
    return result >= Integer.MAX_VALUE / 2 ? -1 : result;
  }

  private static int memoSolve(int[] coins, int amount, int[] cache) {
    if (amount == 0) {
      return 0;
    }
    if (amount < 0) {
      return Integer.MAX_VALUE / 2;
    }
    if (cache[amount] != Integer.MIN_VALUE) {
      return cache[amount];
    }
    int best = Integer.MAX_VALUE / 2;
    for (int coin : coins) {
      best = Math.min(best, 1 + memoSolve(coins, amount - coin, cache));
    }
    cache[amount] = best;
    return best;
  }

  static int tabulation(int[] coins, int amount) {
    int[] dp = new int[amount + 1];
    Arrays.fill(dp, amount + 1);
    dp[0] = 0;
    for (int value = 1; value <= amount; value++) {
      for (int coin : coins) {
        if (coin <= value) {
          dp[value] = Math.min(dp[value], 1 + dp[value - coin]);
        }
      }
    }
    return dp[amount] > amount ? -1 : dp[amount];
  }

  static int greedyLargestFirst(int[] coins, int amount) {
    int[] sorted = coins.clone();
    Arrays.sort(sorted);
    int used = 0;
    int remaining = amount;
    for (int i = sorted.length - 1; i >= 0; i--) {
      while (remaining >= sorted[i]) {
        remaining -= sorted[i];
        used++;
      }
    }
    return remaining == 0 ? used : -1;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Coin Change (LC 322): fewest coins for an amount (knapsack cousin) ===");
    System.out.println(
        "  STATE dp[amt]=fewest coins for amount amt = 1 + min over coins dp[amt-coin]");
    System.out.println();

    int[] coins = {1, 3, 4};
    int amount = 6;
    System.out.println("  coins " + Arrays.toString(coins) + ", amount " + amount);
    int[] dp = new int[amount + 1];
    Arrays.fill(dp, amount + 1);
    dp[0] = 0;
    for (int value = 1; value <= amount; value++) {
      for (int coin : coins) {
        if (coin <= value) {
          dp[value] = Math.min(dp[value], 1 + dp[value - coin]);
        }
      }
    }
    System.out.println("    dp table = " + Arrays.toString(dp) + "  (index = amount)");
    System.out.println("    answer dp[6] = " + dp[6] + "  (3 + 3)");
    System.out.println();

    System.out.println("  WHERE GREEDY FAILS (the classic counterexample):");
    System.out.println(
        "    greedy largest-first: 4 + 1 + 1 = " + greedyLargestFirst(coins, 6) + " coins (WRONG)");
    System.out.println(
        "    DP optimal:                      " + tabulation(coins, 6) + " coins (3 + 3)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    amount 0            -> " + tabulation(coins, 0));
    System.out.println("    unreachable {2}, 3  -> " + tabulation(new int[] {2}, 3));
    System.out.println("    memo agrees on {1,3,4},6 -> " + memo(coins, 6));
    System.out.println(
        "    US coins {1,5,10,25}, 30 greedy="
            + greedyLargestFirst(new int[] {1, 5, 10, 25}, 30)
            + " dp="
            + tabulation(new int[] {1, 5, 10, 25}, 30)
            + " (greedy happens to work here)");
  }
}
