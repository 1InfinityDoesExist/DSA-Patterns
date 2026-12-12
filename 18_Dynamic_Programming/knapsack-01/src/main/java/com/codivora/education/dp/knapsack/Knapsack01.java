package com.codivora.education.dp.knapsack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class Knapsack01 {

  private Knapsack01() {}

  static int tableFull(int[] weight, int[] value, int capacity, List<Integer> chosen) {
    int n = weight.length;
    int[][] dp = new int[n + 1][capacity + 1];
    for (int i = 1; i <= n; i++) {
      for (int cap = 0; cap <= capacity; cap++) {
        dp[i][cap] = dp[i - 1][cap];
        if (weight[i - 1] <= cap) {
          dp[i][cap] = Math.max(dp[i][cap], dp[i - 1][cap - weight[i - 1]] + value[i - 1]);
        }
      }
    }
    int cap = capacity;
    for (int i = n; i >= 1; i--) {
      if (dp[i][cap] != dp[i - 1][cap]) {
        chosen.add(i - 1);
        cap -= weight[i - 1];
      }
    }
    return dp[n][capacity];
  }

  static int oneDimensionBackward(int[] weight, int[] value, int capacity) {
    int[] dp = new int[capacity + 1];
    for (int i = 0; i < weight.length; i++) {
      for (int cap = capacity; cap >= weight[i]; cap--) {
        dp[cap] = Math.max(dp[cap], dp[cap - weight[i]] + value[i]);
      }
    }
    return dp[capacity];
  }

  static int unboundedForward(int[] weight, int[] value, int capacity) {
    int[] dp = new int[capacity + 1];
    for (int i = 0; i < weight.length; i++) {
      for (int cap = weight[i]; cap <= capacity; cap++) {
        dp[cap] = Math.max(dp[cap], dp[cap - weight[i]] + value[i]);
      }
    }
    return dp[capacity];
  }

  public static void main(String[] args) {
    System.out.println("=== 0/1 Knapsack: dp[i][cap]=best using first i items, TAKE or SKIP ===");
    System.out.println("  items A(1,1) B(3,4) C(4,5), capacity W=4");
    System.out.println();

    int[] weight = {1, 3, 4};
    int[] value = {1, 4, 5};
    String[] names = {"A", "B", "C"};
    int capacity = 4;

    int[][] dp = new int[weight.length + 1][capacity + 1];
    for (int i = 1; i <= weight.length; i++) {
      for (int cap = 0; cap <= capacity; cap++) {
        dp[i][cap] = dp[i - 1][cap];
        if (weight[i - 1] <= cap) {
          dp[i][cap] = Math.max(dp[i][cap], dp[i - 1][cap - weight[i - 1]] + value[i - 1]);
        }
      }
      System.out.println("    after " + names[i - 1] + ": " + Arrays.toString(dp[i]));
    }
    System.out.println("  best value = " + dp[weight.length][capacity]);
    System.out.println();

    List<Integer> chosen = new ArrayList<>();
    int best = tableFull(weight, value, capacity, chosen);
    List<String> picked = new ArrayList<>();
    for (int idx : chosen) {
      picked.add(names[idx]);
    }
    System.out.println("  recovered choice (back-trace): " + picked + " -> value " + best);
    System.out.println();

    System.out.println(
        "  1-D rolling array, capacity loop BACKWARD (each item once) = "
            + oneDimensionBackward(weight, value, capacity));
    System.out.println(
        "  same array FORWARD becomes UNBOUNDED knapsack (reuse items)  = "
            + unboundedForward(weight, value, capacity));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    capacity 0          -> " + oneDimensionBackward(weight, value, 0));
    System.out.println(
        "    no items            -> " + oneDimensionBackward(new int[0], new int[0], 4));
    System.out.println(
        "    item too heavy {5}/W=4 -> " + oneDimensionBackward(new int[] {5}, new int[] {10}, 4));
  }
}
