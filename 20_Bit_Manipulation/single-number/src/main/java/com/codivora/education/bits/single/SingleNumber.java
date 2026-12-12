package com.codivora.education.bits.single;

import java.util.Arrays;

public final class SingleNumber {

  private SingleNumber() {}

  static int singleNumber(int[] nums) {
    int accumulator = 0;
    for (int value : nums) {
      accumulator ^= value;
    }
    return accumulator;
  }

  static int missingNumber(int[] nums) {
    int accumulator = nums.length;
    for (int i = 0; i < nums.length; i++) {
      accumulator ^= i ^ nums[i];
    }
    return accumulator;
  }

  static int singleAmongTriples(int[] nums) {
    int result = 0;
    for (int bit = 0; bit < 32; bit++) {
      int sum = 0;
      for (int value : nums) {
        sum += (value >> bit) & 1;
      }
      if (sum % 3 != 0) {
        result |= (1 << bit);
      }
    }
    return result;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Single Number (LC 136): XOR everything, pairs cancel, the loner survives ===");
    System.out.println("  laws: x ^ x = 0, x ^ 0 = x, order does not matter");
    System.out.println();

    int[] nums = {4, 1, 2, 1, 2};
    System.out.println("  nums = " + Arrays.toString(nums));
    int accumulator = 0;
    for (int value : nums) {
      int next = accumulator ^ value;
      System.out.println("    acc " + accumulator + " ^ " + value + " = " + next);
      accumulator = next;
    }
    System.out.println("    single = " + accumulator + "  (reorder as (1^1)^(2^2)^4 = 4)");
    System.out.println();

    System.out.println(
        "  Missing Number (LC 268): XOR indices 0..n with values, survivor is missing");
    int[] withGap = {3, 0, 1};
    System.out.println(
        "    " + Arrays.toString(withGap) + " over 0..3 -> " + missingNumber(withGap));
    System.out.println();

    System.out.println("  Single among triples (LC 137): per-bit count mod 3");
    int[] triples = {2, 2, 3, 2};
    System.out.println("    " + Arrays.toString(triples) + " -> " + singleAmongTriples(triples));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    single element [7]     -> " + singleNumber(new int[] {7}));
    System.out.println("    loner is 0 [0,5,5]     -> " + singleNumber(new int[] {0, 5, 5}));
    System.out.println("    missing is last [0,1,2]-> " + missingNumber(new int[] {0, 1, 2}));
  }
}
