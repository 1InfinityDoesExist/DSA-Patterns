package com.codivora.education.stack.rainwater;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public final class TrappingRainWater {

  private TrappingRainWater() {}

  static int trap(int[] height) {
    Deque<Integer> stack = new ArrayDeque<>();
    int water = 0;
    for (int i = 0; i < height.length; i++) {
      while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
        int floor = stack.pop();
        if (stack.isEmpty()) {
          break;
        }
        int left = stack.peek();
        int width = i - left - 1;
        int bounded = Math.min(height[left], height[i]) - height[floor];
        int added = width * bounded;
        water += added;
        System.out.printf(
            "    basin between walls %d(h=%d) and %d(h=%d) over floor h=%d -> width=%d depth=%d +%d (total %d)%n",
            left, height[left], i, height[i], height[floor], width, bounded, added, water);
      }
      stack.push(i);
    }
    return water;
  }

  static void run(int[] height) {
    System.out.printf("  trap(%s)%n", Arrays.toString(height));
    System.out.println("  = " + trap(height));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Trapping Rain Water (LC 42), stack solution ===");
    System.out.println("  keep a decreasing stack of wall indices; a taller bar closes basins.");
    System.out.println("  each pop is a floor; water = width * (min(left,right) wall - floor).");
    System.out.println();

    run(new int[] {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1});
    run(new int[] {4, 2, 0, 3, 2, 5});
    run(new int[] {3, 0, 2, 0, 4});
    run(new int[] {1, 2, 3, 4});
  }
}
