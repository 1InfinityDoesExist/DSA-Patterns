package com.codivora.education.twopointers.container;

import java.util.Arrays;

public final class ContainerWithMostWater {

  private ContainerWithMostWater() {}

  static int maxArea(int[] heights) {
    int left = 0;
    int right = heights.length - 1;
    int best = 0;
    System.out.println("  heights = " + Arrays.toString(heights));
    while (left < right) {
      int width = right - left;
      int height = Math.min(heights[left], heights[right]);
      int area = width * height;
      if (area > best) {
        best = area;
      }
      System.out.printf(
          "    left=%d(%d) right=%d(%d) width=%d area=%d best=%d%n",
          left, heights[left], right, heights[right], width, area, best);
      if (heights[left] < heights[right]) {
        left++;
      } else {
        right--;
      }
    }
    return best;
  }

  public static void main(String[] args) {
    System.out.println("=== Container With Most Water (move the shorter wall, O(n)) ===");

    int[] heights = {1, 8, 6, 2, 5, 4, 8, 3, 7};
    System.out.println("  max area = " + maxArea(heights));
    System.out.println();

    int[] increasing = {1, 2, 3, 4, 5};
    System.out.println("  edge strictly increasing max area = " + maxArea(increasing));
    System.out.println();

    int[] flat = {6, 6, 6, 6};
    System.out.println("  edge flat walls max area = " + maxArea(flat));
    System.out.println();

    int[] two = {3, 9};
    System.out.println("  edge two walls max area = " + maxArea(two));
  }
}
