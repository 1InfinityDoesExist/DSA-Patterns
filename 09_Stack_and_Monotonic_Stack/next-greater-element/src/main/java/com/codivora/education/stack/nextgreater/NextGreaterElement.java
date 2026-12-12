package com.codivora.education.stack.nextgreater;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public final class NextGreaterElement {

  private NextGreaterElement() {}

  static int[] nextGreater(int[] a) {
    int n = a.length;
    int[] ans = new int[n];
    Arrays.fill(ans, -1);
    Deque<Integer> stack = new ArrayDeque<>();
    for (int i = 0; i < n; i++) {
      while (!stack.isEmpty() && a[i] > a[stack.peek()]) {
        int popped = stack.pop();
        ans[popped] = a[i];
        System.out.printf(
            "    a[%d]=%d > a[%d]=%d -> POP, ans[%d]=%d%n",
            i, a[i], popped, a[popped], popped, a[i]);
      }
      stack.push(i);
      System.out.printf("    push index %d (value %d), stack=%s%n", i, a[i], stackValues(a, stack));
    }
    return ans;
  }

  private static String stackValues(int[] a, Deque<Integer> stack) {
    StringBuilder sb = new StringBuilder("[");
    boolean first = true;
    for (int index : stack) {
      if (!first) {
        sb.append(", ");
      }
      sb.append(a[index]);
      first = false;
    }
    return sb.append("]").toString();
  }

  static void run(int[] a) {
    System.out.printf("  nextGreater(%s)%n", Arrays.toString(a));
    System.out.println("  = " + Arrays.toString(nextGreater(a)));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Next Greater Element (monotonic stack, O(n)) ===");
    System.out.println(
        "  decreasing index stack; while newcomer beats the top, POP -- it IS the answer.");
    System.out.println("  'greater' is strict (>), so equal values stay; leftovers get -1.");
    System.out.println("  each element pushed once, popped at most once -> O(n).");
    System.out.println();

    run(new int[] {2, 1, 2, 4, 3});
    run(new int[] {2, 1, 5, 3, 4});
    run(new int[] {5, 4, 3, 2, 1});
    run(new int[] {1, 2, 3, 4, 5});
  }
}
