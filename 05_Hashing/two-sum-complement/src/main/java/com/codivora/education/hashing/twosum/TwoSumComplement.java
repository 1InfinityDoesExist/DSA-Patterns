package com.codivora.education.hashing.twosum;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class TwoSumComplement {

  private TwoSumComplement() {}

  static int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> seen = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
      int complement = target - nums[i];
      System.out.printf("    i=%d value=%d need complement %d%n", i, nums[i], complement);
      if (seen.containsKey(complement)) {
        System.out.printf(
            "      hit! complement %d was at index %d%n", complement, seen.get(complement));
        return new int[] {seen.get(complement), i};
      }
      seen.put(nums[i], i);
    }
    return new int[] {-1, -1};
  }

  static boolean hasDistinctPair(int[] nums, int target) {
    Map<Integer, Integer> seen = new HashMap<>();
    for (int value : nums) {
      if (seen.containsKey(target - value)) {
        return true;
      }
      seen.merge(value, 1, Integer::sum);
    }
    return false;
  }

  public static void main(String[] args) {
    System.out.println("=== Two Sum (unsorted): complement lookup with a HashMap (O(n)) ===");

    int[] nums = {2, 7, 11, 15};
    int target = 9;
    System.out.println("  nums = " + Arrays.toString(nums) + " target=" + target);
    System.out.println("  indices = " + Arrays.toString(twoSum(nums, target)));
    System.out.println();

    int[] second = {3, 2, 4};
    System.out.println("  nums = " + Arrays.toString(second) + " target=6");
    System.out.println("  indices = " + Arrays.toString(twoSum(second, 6)));
    System.out.println();

    int[] duplicates = {3, 3};
    System.out.println(
        "  edge duplicate values target=6 = " + Arrays.toString(twoSum(duplicates, 6)));
    System.out.println("  edge no pair target=100 = " + Arrays.toString(twoSum(nums, 100)));
    System.out.println(
        "  hasDistinctPair([1,4,45,6,10], 16) = "
            + hasDistinctPair(new int[] {1, 4, 45, 6, 10}, 16));
  }
}
