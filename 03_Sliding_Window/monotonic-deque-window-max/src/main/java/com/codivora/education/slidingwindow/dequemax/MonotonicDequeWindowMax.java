package com.codivora.education.slidingwindow.dequemax;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public final class MonotonicDequeWindowMax {

  private MonotonicDequeWindowMax() {}

  static int[] maxSlidingWindow(int[] nums, int k) {
    int n = nums.length;
    if (n == 0 || k == 0) {
      return new int[0];
    }
    int[] result = new int[n - k + 1];
    Deque<Integer> deque = new ArrayDeque<>();
    for (int right = 0; right < n; right++) {
      while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[right]) {
        deque.pollLast();
      }
      deque.offerLast(right);
      if (deque.peekFirst() <= right - k) {
        deque.pollFirst();
      }
      if (right >= k - 1) {
        result[right - k + 1] = nums[deque.peekFirst()];
        System.out.printf(
            "    window ending at %d -> max=%d (indices %s)%n",
            right, nums[deque.peekFirst()], deque);
      }
    }
    return result;
  }

  public static void main(String[] args) {
    System.out.println("=== Sliding Window Maximum via a Monotonic Deque (O(n)) ===");

    int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
    int k = 3;
    System.out.println("  nums = " + Arrays.toString(nums) + " k=" + k);
    System.out.println("  maxima = " + Arrays.toString(maxSlidingWindow(nums, k)));
    System.out.println();

    int[] increasing = {1, 2, 3, 4, 5};
    System.out.println(
        "  edge increasing k=2 = " + Arrays.toString(maxSlidingWindow(increasing, 2)));
    System.out.println();

    int[] decreasing = {5, 4, 3, 2, 1};
    System.out.println(
        "  edge decreasing k=2 = " + Arrays.toString(maxSlidingWindow(decreasing, 2)));
    System.out.println();

    int[] single = {9, 8, 7};
    System.out.println("  edge k=1 = " + Arrays.toString(maxSlidingWindow(single, 1)));
  }
}
