package com.codivora.education.bits.twosingles;

import java.util.Arrays;

public final class TwoSingleNumbers {

  private TwoSingleNumbers() {}

  static int[] twoSingles(int[] nums) {
    int xorAll = 0;
    for (int value : nums) {
      xorAll ^= value;
    }
    int lowestDiffBit = xorAll & -xorAll;
    int groupA = 0;
    int groupB = 0;
    for (int value : nums) {
      if ((value & lowestDiffBit) != 0) {
        groupA ^= value;
      } else {
        groupB ^= value;
      }
    }
    return new int[] {Math.min(groupA, groupB), Math.max(groupA, groupB)};
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Two Single Numbers (LC 260): XOR all, then split on a differing bit ===");
    System.out.println("  XOR everything = a ^ b; a set bit of a^b is 1 in exactly one of a, b");
    System.out.println("  use that bit to partition all numbers, then XOR each group separately");
    System.out.println();

    int[] nums = {1, 2, 1, 3, 2, 5};
    System.out.println("  nums = " + Arrays.toString(nums));
    int xorAll = 0;
    for (int value : nums) {
      xorAll ^= value;
    }
    int lowestDiffBit = xorAll & -xorAll;
    System.out.println("    a ^ b       = " + xorAll + " (" + Integer.toBinaryString(xorAll) + ")");
    System.out.println("    lowest diff = " + lowestDiffBit + " (isolated via diff & -diff)");
    System.out.println("    answer      = " + Arrays.toString(twoSingles(nums)) + "  (3 and 5)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    exactly two elements [7,9] -> " + Arrays.toString(twoSingles(new int[] {7, 9})));
    System.out.println(
        "    one loner is 0 [0,4,4,6]   -> " + Arrays.toString(twoSingles(new int[] {0, 4, 4, 6})));
    System.out.println(
        "    negatives [-1,-1,2,7]      -> "
            + Arrays.toString(twoSingles(new int[] {-1, -1, 2, 7})));
  }
}
