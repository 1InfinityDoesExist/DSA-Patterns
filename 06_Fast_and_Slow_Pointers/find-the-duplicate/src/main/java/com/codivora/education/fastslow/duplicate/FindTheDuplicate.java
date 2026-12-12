package com.codivora.education.fastslow.duplicate;

import java.util.Arrays;

public final class FindTheDuplicate {

  private FindTheDuplicate() {}

  static int findDuplicate(int[] nums) {
    int slow = nums[0];
    int fast = nums[0];
    System.out.println("    phase 1: read index i as a node whose next is nums[i]");
    do {
      slow = nums[slow];
      fast = nums[nums[fast]];
      System.out.printf("      slow=%d fast=%d%n", slow, fast);
    } while (slow != fast);

    System.out.println("    phase 2: reset one pointer to index 0, walk both at speed 1");
    slow = nums[0];
    while (slow != fast) {
      System.out.printf("      slow=%d fast=%d%n", slow, fast);
      slow = nums[slow];
      fast = nums[fast];
    }
    System.out.printf("      meet at %d -> the cycle entrance is the duplicate%n", slow);
    return slow;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Find the duplicate (LC 287): the array IS a linked list (O(1) space) ===");
    System.out.println("  values in 1..n force a cycle; two equal values send two arrows into");
    System.out.println("  one node -- the entrance -- whose index-value is the duplicate.");
    System.out.println();

    int[] a = {1, 3, 4, 2, 2};
    System.out.println("  nums = " + Arrays.toString(a));
    System.out.println("  duplicate = " + findDuplicate(a));
    System.out.println();

    int[] b = {3, 1, 3, 4, 2};
    System.out.println("  nums = " + Arrays.toString(b));
    System.out.println("  duplicate = " + findDuplicate(b));
    System.out.println();

    int[] c = {2, 2, 2, 2, 2};
    System.out.println("  edge every value equal -> nums = " + Arrays.toString(c));
    System.out.println("  duplicate = " + findDuplicate(c));
  }
}
