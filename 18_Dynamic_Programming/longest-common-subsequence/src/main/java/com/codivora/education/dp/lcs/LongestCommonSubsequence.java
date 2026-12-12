package com.codivora.education.dp.lcs;

public final class LongestCommonSubsequence {

  private LongestCommonSubsequence() {}

  static int length(String a, String b) {
    int m = a.length();
    int n = b.length();
    int[][] dp = new int[m + 1][n + 1];
    for (int i = 1; i <= m; i++) {
      for (int j = 1; j <= n; j++) {
        if (a.charAt(i - 1) == b.charAt(j - 1)) {
          dp[i][j] = dp[i - 1][j - 1] + 1;
        } else {
          dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
        }
      }
    }
    return dp[m][n];
  }

  static String recover(String a, String b) {
    int m = a.length();
    int n = b.length();
    int[][] dp = new int[m + 1][n + 1];
    for (int i = 1; i <= m; i++) {
      for (int j = 1; j <= n; j++) {
        if (a.charAt(i - 1) == b.charAt(j - 1)) {
          dp[i][j] = dp[i - 1][j - 1] + 1;
        } else {
          dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
        }
      }
    }
    StringBuilder sb = new StringBuilder();
    int i = m;
    int j = n;
    while (i > 0 && j > 0) {
      if (a.charAt(i - 1) == b.charAt(j - 1)) {
        sb.append(a.charAt(i - 1));
        i--;
        j--;
      } else if (dp[i - 1][j] >= dp[i][j - 1]) {
        i--;
      } else {
        j--;
      }
    }
    return sb.reverse().toString();
  }

  static int spaceOptimized(String a, String b) {
    int n = b.length();
    int[] prev = new int[n + 1];
    for (int i = 1; i <= a.length(); i++) {
      int[] current = new int[n + 1];
      for (int j = 1; j <= n; j++) {
        if (a.charAt(i - 1) == b.charAt(j - 1)) {
          current[j] = prev[j - 1] + 1;
        } else {
          current[j] = Math.max(prev[j], current[j - 1]);
        }
      }
      prev = current;
    }
    return prev[n];
  }

  public static void main(String[] args) {
    System.out.println("=== Longest Common Subsequence (LC 1143): two strings as a 2-D grid ===");
    System.out.println("  MATCH: 1+diagonal   MISMATCH: max(up, left)");
    System.out.println();

    String a = "ABCBDAB";
    String b = "BDCABA";
    System.out.println("  a = " + a + "  b = " + b);
    System.out.println("    LCS length = " + length(a, b));
    System.out.println("    one LCS     = " + recover(a, b));
    System.out.println();

    System.out.println("  small example ABC vs AC:");
    System.out.println(
        "    length = " + length("ABC", "AC") + "  subsequence = " + recover("ABC", "AC"));
    System.out.println("  space-optimized (two rows) agrees: " + spaceOptimized(a, b));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    empty vs ABC        -> " + length("", "ABC"));
    System.out.println("    identical strings   -> " + length("HELLO", "HELLO"));
    System.out.println("    no common chars     -> " + length("ABC", "XYZ"));
  }
}
