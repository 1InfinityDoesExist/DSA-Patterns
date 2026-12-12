package com.codivora.education.dp.edit;

import java.util.Arrays;

public final class EditDistance {

  private EditDistance() {}

  static int distance(String a, String b) {
    int m = a.length();
    int n = b.length();
    int[][] dp = new int[m + 1][n + 1];
    for (int i = 0; i <= m; i++) {
      dp[i][0] = i;
    }
    for (int j = 0; j <= n; j++) {
      dp[0][j] = j;
    }
    for (int i = 1; i <= m; i++) {
      for (int j = 1; j <= n; j++) {
        if (a.charAt(i - 1) == b.charAt(j - 1)) {
          dp[i][j] = dp[i - 1][j - 1];
        } else {
          int delete = dp[i - 1][j];
          int insert = dp[i][j - 1];
          int replace = dp[i - 1][j - 1];
          dp[i][j] = 1 + Math.min(replace, Math.min(delete, insert));
        }
      }
    }
    return dp[m][n];
  }

  static int spaceOptimized(String a, String b) {
    int n = b.length();
    int[] prev = new int[n + 1];
    for (int j = 0; j <= n; j++) {
      prev[j] = j;
    }
    for (int i = 1; i <= a.length(); i++) {
      int[] current = new int[n + 1];
      current[0] = i;
      for (int j = 1; j <= n; j++) {
        if (a.charAt(i - 1) == b.charAt(j - 1)) {
          current[j] = prev[j - 1];
        } else {
          current[j] = 1 + Math.min(prev[j - 1], Math.min(prev[j], current[j - 1]));
        }
      }
      prev = current;
    }
    return prev[n];
  }

  public static void main(String[] args) {
    System.out.println("=== Edit Distance (LC 72): min insert/delete/replace to turn a into b ===");
    System.out.println("  MATCH: diagonal (free)   MISMATCH: 1 + min(delete, insert, replace)");
    System.out.println();

    String a = "horse";
    String b = "ros";
    System.out.println("  a = " + a + "  b = " + b);
    int m = a.length();
    int n = b.length();
    int[][] dp = new int[m + 1][n + 1];
    for (int i = 0; i <= m; i++) {
      dp[i][0] = i;
    }
    for (int j = 0; j <= n; j++) {
      dp[0][j] = j;
    }
    for (int i = 1; i <= m; i++) {
      for (int j = 1; j <= n; j++) {
        if (a.charAt(i - 1) == b.charAt(j - 1)) {
          dp[i][j] = dp[i - 1][j - 1];
        } else {
          dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
        }
      }
    }
    for (int[] row : dp) {
      System.out.println("    " + Arrays.toString(row));
    }
    System.out.println("  distance = " + dp[m][n] + "  (horse -> rorse -> rose -> ros)");
    System.out.println();

    System.out.println("  CAT -> CUT = " + distance("CAT", "CUT") + "  (one replace)");
    System.out.println("  space-optimized agrees on horse/ros: " + spaceOptimized(a, b));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    empty -> ABC (3 inserts) -> " + distance("", "ABC"));
    System.out.println("    ABC -> empty (3 deletes) -> " + distance("ABC", ""));
    System.out.println("    identical                -> " + distance("SAME", "SAME"));
  }
}
