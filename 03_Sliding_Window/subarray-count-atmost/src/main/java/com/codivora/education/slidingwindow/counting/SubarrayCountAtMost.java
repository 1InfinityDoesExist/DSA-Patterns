package com.codivora.education.slidingwindow.counting;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class SubarrayCountAtMost {

  private SubarrayCountAtMost() {}

  static int numSubarrayProductLessThanK(int[] nums, int k) {
    if (k <= 1) {
      return 0;
    }
    int product = 1;
    int left = 0;
    int count = 0;
    for (int right = 0; right < nums.length; right++) {
      product *= nums[right];
      while (product >= k) {
        product /= nums[left];
        left++;
      }
      count += right - left + 1;
    }
    return count;
  }

  static int subarraysWithKDistinct(int[] nums, int k) {
    return atMostKDistinct(nums, k) - atMostKDistinct(nums, k - 1);
  }

  private static int atMostKDistinct(int[] nums, int k) {
    Map<Integer, Integer> counts = new HashMap<>();
    int left = 0;
    int total = 0;
    for (int right = 0; right < nums.length; right++) {
      counts.merge(nums[right], 1, Integer::sum);
      while (counts.size() > k) {
        counts.merge(nums[left], -1, Integer::sum);
        if (counts.get(nums[left]) == 0) {
          counts.remove(nums[left]);
        }
        left++;
      }
      total += right - left + 1;
    }
    return total;
  }

  public static void main(String[] args) {
    System.out.println("=== Counting Subarrays: the atMost(K) - atMost(K-1) trick (O(n)) ===");

    int[] products = {10, 5, 2, 6};
    System.out.println(
        "  "
            + Arrays.toString(products)
            + " product < 100 count = "
            + numSubarrayProductLessThanK(products, 100));
    System.out.println();

    int[] nums = {1, 2, 1, 2, 3};
    int k = 2;
    int atMostK = subarraysWithKDistinct(nums, k) + atMostKDistinct(nums, k - 1);
    System.out.println("  " + Arrays.toString(nums) + " atMost(" + k + ") distinct = " + atMostK);
    System.out.println("  exactly " + k + " distinct = " + subarraysWithKDistinct(nums, k));
    System.out.println();

    int[] threes = {1, 2, 1, 3, 4};
    System.out.println(
        "  "
            + Arrays.toString(threes)
            + " exactly 3 distinct = "
            + subarraysWithKDistinct(threes, 3));
    System.out.println();

    System.out.println("  edge product k<=1 count = " + numSubarrayProductLessThanK(products, 0));
  }
}
