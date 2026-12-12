package com.codivora.education.bits.kernighan;

public final class CountSetBits {

  private CountSetBits() {}

  static int kernighan(int n) {
    int count = 0;
    while (n != 0) {
      n &= (n - 1);
      count++;
    }
    return count;
  }

  static int naivePerBit(int n) {
    int count = 0;
    for (int i = 0; i < 32; i++) {
      if ((n >>> i & 1) == 1) {
        count++;
      }
    }
    return count;
  }

  static int[] countingBitsDp(int limit) {
    int[] dp = new int[limit + 1];
    for (int i = 1; i <= limit; i++) {
      dp[i] = dp[i & (i - 1)] + 1;
    }
    return dp;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Count Set Bits (LC 191): Kernighan drops the lowest set bit each step ===");
    System.out.println("  n &= (n-1) erases the lowest 1; loop runs once PER set bit, O(popcount)");
    System.out.println();

    int n = 13;
    System.out.println("  n = 13 = " + Integer.toBinaryString(n));
    int trace = n;
    int steps = 0;
    while (trace != 0) {
      int next = trace & (trace - 1);
      System.out.println(
          "    "
              + String.format("%4s", Integer.toBinaryString(trace)).replace(' ', '0')
              + " & "
              + String.format("%4s", Integer.toBinaryString(trace - 1)).replace(' ', '0')
              + " = "
              + String.format("%4s", Integer.toBinaryString(next)).replace(' ', '0'));
      trace = next;
      steps++;
    }
    System.out.println("    stopped after " + steps + " steps -> " + steps + " set bits");
    System.out.println();

    System.out.println("  Counting Bits DP (LC 338): dp[i]=dp[i & (i-1)]+1 for 0..8:");
    System.out.println("    " + java.util.Arrays.toString(countingBitsDp(8)));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    count(0)        = " + kernighan(0));
    System.out.println("    count(-1 all set) = " + kernighan(-1) + "  (Kernighan is sign-safe)");
    System.out.println("    count(Integer.MAX_VALUE) = " + kernighan(Integer.MAX_VALUE));
    System.out.println(
        "    kernighan == naive on 123456? " + (kernighan(123456) == naivePerBit(123456)));
    System.out.println(
        "    matches Integer.bitCount(13)? " + (kernighan(13) == Integer.bitCount(13)));
  }
}
