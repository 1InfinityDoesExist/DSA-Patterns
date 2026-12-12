package com.codivora.education.prefixsum.contiguous;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class ContiguousArray {

  private ContiguousArray() {}

  static int findMaxLength(int[] nums) {
    Map<Integer, Integer> firstIndex = new HashMap<>();
    firstIndex.put(0, -1);
    int balance = 0;
    int best = 0;
    for (int i = 0; i < nums.length; i++) {
      balance += nums[i] == 1 ? 1 : -1;
      if (firstIndex.containsKey(balance)) {
        int length = i - firstIndex.get(balance);
        if (length > best) {
          best = length;
        }
        System.out.printf(
            "    i=%d balance=%d seen at %d -> length %d best=%d%n",
            i, balance, firstIndex.get(balance), length, best);
      } else {
        firstIndex.put(balance, i);
        System.out.printf("    i=%d balance=%d first seen, store index%n", i, balance);
      }
    }
    return best;
  }

  public static void main(String[] args) {
    System.out.println("=== Contiguous Array: longest subarray with equal 0s and 1s ===");
    System.out.println("  (count map vs FIRST-index map: keep the earliest index of each balance)");
    System.out.println();

    int[] nums = {0, 1, 0, 0, 1, 1, 0};
    System.out.println("  " + Arrays.toString(nums));
    System.out.println("  max length = " + findMaxLength(nums));
    System.out.println();

    int[] simple = {0, 1};
    System.out.println("  edge [0,1] = " + findMaxLength(simple));
    int[] none = {1, 1, 1};
    System.out.println("  edge all ones = " + findMaxLength(none));
    int[] balanced = {0, 0, 1, 0, 0, 0, 1, 1};
    System.out.println(
        "  " + Arrays.toString(balanced) + " max length = " + findMaxLength(balanced));
  }
}
