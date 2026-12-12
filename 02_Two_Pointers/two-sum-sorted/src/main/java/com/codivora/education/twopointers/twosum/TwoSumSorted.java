package com.codivora.education.twopointers.twosum;

import java.util.Arrays;

public final class TwoSumSorted {

  private TwoSumSorted() {}

  static int[] twoSum(int[] sorted, int target) {
    int left = 0;
    int right = sorted.length - 1;
    System.out.printf("  target=%d on %s%n", target, Arrays.toString(sorted));
    while (left < right) {
      int sum = sorted[left] + sorted[right];
      System.out.printf(
          "    left=%d(%d) right=%d(%d) sum=%d%n", left, sorted[left], right, sorted[right], sum);
      if (sum == target) {
        return new int[] {left, right};
      }
      if (sum < target) {
        left++;
      } else {
        right--;
      }
    }
    return new int[] {-1, -1};
  }

  static boolean hasPairWithDifference(int[] sorted, int diff) {
    int slow = 0;
    int fast = 1;
    while (fast < sorted.length) {
      int current = sorted[fast] - sorted[slow];
      if (current == diff && slow != fast) {
        return true;
      }
      if (current < diff) {
        fast++;
      } else {
        slow++;
        if (slow == fast) {
          fast++;
        }
      }
    }
    return false;
  }

  public static void main(String[] args) {
    System.out.println("=== Two-Sum on a Sorted Array (converging pointers, O(n)) ===");

    int[] sorted = {2, 3, 5, 8, 11, 15};
    int[] pair = twoSum(sorted, 13);
    System.out.printf(
        "  found indices %s -> values (%d, %d)%n",
        Arrays.toString(pair), sorted[pair[0]], sorted[pair[1]]);
    System.out.println();

    int[] noPair = twoSum(sorted, 100);
    System.out.println("  target 100 -> " + Arrays.toString(noPair) + " (no pair)");
    System.out.println();

    System.out.println("  pair-with-difference 6 exists = " + hasPairWithDifference(sorted, 6));
    System.out.println("  pair-with-difference 1 exists = " + hasPairWithDifference(sorted, 1));
    System.out.println();

    int[] two = {1, 9};
    System.out.println("  edge two-element target 10 = " + Arrays.toString(twoSum(two, 10)));
  }
}
