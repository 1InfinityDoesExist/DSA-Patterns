package com.codivora.education.twopointers.rainwater;

import java.util.Arrays;

public final class TrappingRainWater {

  private TrappingRainWater() {}

  static int trap(int[] heights) {
    int left = 0;
    int right = heights.length - 1;
    int leftMax = 0;
    int rightMax = 0;
    int water = 0;
    System.out.println("  heights = " + Arrays.toString(heights));
    while (left < right) {
      if (heights[left] < heights[right]) {
        leftMax = Math.max(leftMax, heights[left]);
        int trapped = leftMax - heights[left];
        water += trapped;
        System.out.printf(
            "    left=%d h=%d leftMax=%d +%d water=%d%n",
            left, heights[left], leftMax, trapped, water);
        left++;
      } else {
        rightMax = Math.max(rightMax, heights[right]);
        int trapped = rightMax - heights[right];
        water += trapped;
        System.out.printf(
            "    right=%d h=%d rightMax=%d +%d water=%d%n",
            right, heights[right], rightMax, trapped, water);
        right--;
      }
    }
    return water;
  }

  public static void main(String[] args) {
    System.out.println("=== Trapping Rain Water (shorter side is safe, O(n) time O(1) space) ===");

    int[] heights = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
    System.out.println("  total trapped = " + trap(heights));
    System.out.println();

    int[] noWater = {1, 2, 3, 4, 5};
    System.out.println("  edge monotonic (no water) = " + trap(noWater));
    System.out.println();

    int[] valley = {5, 0, 5};
    System.out.println("  edge single valley = " + trap(valley));
    System.out.println();

    int[] empty = {};
    System.out.println("  edge empty = " + trap(empty));
  }
}
