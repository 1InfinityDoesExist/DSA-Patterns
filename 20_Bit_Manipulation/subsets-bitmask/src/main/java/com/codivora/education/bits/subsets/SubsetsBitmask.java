package com.codivora.education.bits.subsets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class SubsetsBitmask {

  private SubsetsBitmask() {}

  static List<List<Integer>> subsets(int[] nums) {
    int n = nums.length;
    List<List<Integer>> result = new ArrayList<>();
    for (int mask = 0; mask < (1 << n); mask++) {
      List<Integer> subset = new ArrayList<>();
      for (int i = 0; i < n; i++) {
        if ((mask >> i & 1) == 1) {
          subset.add(nums[i]);
        }
      }
      result.add(subset);
    }
    return result;
  }

  public static void main(String[] args) {
    System.out.println("=== Subsets via Bitmask (LC 78): each number 0..2^n-1 IS a subset ===");
    System.out.println(
        "  bit i on <=> element i included; one counting loop enumerates the power set");
    System.out.println();

    int[] nums = {1, 2, 3};
    System.out.println("  nums = " + Arrays.toString(nums));
    for (int mask = 0; mask < (1 << nums.length); mask++) {
      StringBuilder subset = new StringBuilder("{");
      for (int i = 0; i < nums.length; i++) {
        if ((mask >> i & 1) == 1) {
          subset.append(subset.length() > 1 ? "," : "").append(nums[i]);
        }
      }
      subset.append("}");
      System.out.println(
          "    mask "
              + String.format("%3s", Integer.toBinaryString(mask)).replace(' ', '0')
              + " -> "
              + subset);
    }
    System.out.println("  total subsets = " + subsets(nums).size() + "  (2^3 = 8)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    empty set []   -> " + subsets(new int[0]) + "  (just the empty subset)");
    System.out.println("    single [9]     -> " + subsets(new int[] {9}));
    System.out.println(
        "    size for n=4   -> " + subsets(new int[] {1, 2, 3, 4}).size() + " subsets");
  }
}
