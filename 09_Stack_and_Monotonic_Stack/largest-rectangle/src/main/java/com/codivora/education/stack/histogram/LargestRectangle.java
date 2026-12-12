package com.codivora.education.stack.histogram;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public final class LargestRectangle {

  private LargestRectangle() {}

  static int largestRectangleArea(int[] heights) {
    Deque<Integer> stack = new ArrayDeque<>();
    int best = 0;
    int n = heights.length;
    for (int i = 0; i <= n; i++) {
      int current = i == n ? 0 : heights[i];
      while (!stack.isEmpty() && current < heights[stack.peek()]) {
        int height = heights[stack.pop()];
        int width = stack.isEmpty() ? i : i - stack.peek() - 1;
        int area = height * width;
        System.out.printf(
            "    bar h=%d ends at i=%d -> width=%d, area=%d%s%n",
            height, i, width, area, area > best ? " (new max)" : "");
        best = Math.max(best, area);
      }
      stack.push(i);
    }
    return best;
  }

  static void run(int[] heights) {
    System.out.printf("  largestRectangleArea(%s)%n", Arrays.toString(heights));
    System.out.println("  = " + largestRectangleArea(heights));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Largest Rectangle in Histogram (LC 84): the boss level ===");
    System.out.println("  increasing index stack; a shorter bar ends the reign of taller bars.");
    System.out.println("  on pop: height = popped, width = i - newTop - 1 (or i if stack empty).");
    System.out.println("  a sentinel height 0 at i=n flushes the survivors. O(n).");
    System.out.println();

    run(new int[] {2, 1, 5, 6, 2, 3});
    run(new int[] {2, 4});
    run(new int[] {6, 2, 5, 4, 5, 1, 6});
    run(new int[] {5});
  }
}
