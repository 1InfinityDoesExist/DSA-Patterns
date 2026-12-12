package com.codivora.education.prefixsum.rangesum;

import java.util.Arrays;

public final class RangeSumImmutable {

  private final int[] prefix;

  RangeSumImmutable(int[] nums) {
    prefix = new int[nums.length + 1];
    for (int i = 0; i < nums.length; i++) {
      prefix[i + 1] = prefix[i] + nums[i];
    }
  }

  int sumRange(int left, int right) {
    return prefix[right + 1] - prefix[left];
  }

  int[] prefixTable() {
    return prefix;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Range Sum on an Immutable Array: pay once O(n), query forever O(1) ===");

    int[] nums = {-2, 0, 3, -5, 2, -1};
    RangeSumImmutable engine = new RangeSumImmutable(nums);
    System.out.println("  nums   = " + Arrays.toString(nums));
    System.out.println(
        "  prefix = "
            + Arrays.toString(engine.prefixTable())
            + "  (prefix[i] = sum of first i elements)");
    System.out.println();

    int[][] queries = {{0, 2}, {2, 5}, {0, 5}, {3, 3}};
    for (int[] q : queries) {
      System.out.printf(
          "  sumRange(%d, %d) = prefix[%d] - prefix[%d] = %d%n",
          q[0], q[1], q[1] + 1, q[0], engine.sumRange(q[0], q[1]));
    }
    System.out.println();

    RangeSumImmutable single = new RangeSumImmutable(new int[] {42});
    System.out.println("  edge single element sumRange(0,0) = " + single.sumRange(0, 0));
  }
}
