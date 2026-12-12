package com.codivora.education.prefixsum.prefixxor;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class PrefixXorSubarrays {

  private PrefixXorSubarrays() {}

  static int countSubarraysWithXor(int[] nums, int target) {
    Map<Integer, Integer> counts = new HashMap<>();
    counts.put(0, 1);
    int runningXor = 0;
    int count = 0;
    for (int i = 0; i < nums.length; i++) {
      runningXor ^= nums[i];
      int needed = runningXor ^ target;
      count += counts.getOrDefault(needed, 0);
      System.out.printf(
          "    i=%d val=%d runningXor=%d need=%d count=%d%n",
          i, nums[i], runningXor, needed, count);
      counts.merge(runningXor, 1, Integer::sum);
    }
    return count;
  }

  static int[] xorQueries(int[] arr, int[][] queries) {
    int[] prefix = new int[arr.length + 1];
    for (int i = 0; i < arr.length; i++) {
      prefix[i + 1] = prefix[i] ^ arr[i];
    }
    int[] answers = new int[queries.length];
    for (int i = 0; i < queries.length; i++) {
      answers[i] = prefix[queries[i][1] + 1] ^ prefix[queries[i][0]];
    }
    return answers;
  }

  public static void main(String[] args) {
    System.out.println("=== Prefix-XOR: subarray XOR queries and counting (O(n)) ===");

    int[] nums = {4, 2, 2, 6, 4};
    int target = 6;
    System.out.println("  " + Arrays.toString(nums) + " target xor=" + target);
    System.out.println("  count = " + countSubarraysWithXor(nums, target));
    System.out.println();

    int[] arr = {1, 3, 4, 8};
    int[][] queries = {{0, 1}, {1, 2}, {0, 3}, {3, 3}};
    System.out.println("  xor queries on " + Arrays.toString(arr));
    System.out.println("  answers = " + Arrays.toString(xorQueries(arr, queries)));
    System.out.println();

    int[] zeros = {0, 0, 0};
    System.out.println("  edge all-zero count xor=0 = " + countSubarraysWithXor(zeros, 0));
  }
}
