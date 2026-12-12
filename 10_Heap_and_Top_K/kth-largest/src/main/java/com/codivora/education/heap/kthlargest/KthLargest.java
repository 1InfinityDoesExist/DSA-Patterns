package com.codivora.education.heap.kthlargest;

import java.util.Arrays;
import java.util.PriorityQueue;

public final class KthLargest {

  private KthLargest() {}

  static int findKthLargest(int[] nums, int k) {
    PriorityQueue<Integer> heap = new PriorityQueue<>();
    for (int x : nums) {
      if (heap.size() < k) {
        heap.offer(x);
        System.out.printf("    offer %d -> heap fills to %s%n", x, heap);
      } else if (x > heap.peek()) {
        int evicted = heap.poll();
        heap.offer(x);
        System.out.printf("    %d beats doorman %d -> evict, heap=%s%n", x, evicted, heap);
      } else {
        System.out.printf("    %d <= doorman %d -> skip%n", x, heap.peek());
      }
    }
    return heap.peek();
  }

  static void run(int[] nums, int k) {
    System.out.printf("  findKthLargest(%s, k=%d)%n", Arrays.toString(nums), k);
    System.out.println("  = " + findKthLargest(nums, k));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Kth largest (LC 215): size-K MIN-heap, root is the doorman ===");
    System.out.println(
        "  the min-heap root is the weakest of the current top K -- the only bar to clear.");
    System.out.println("  n items on a size-K heap -> O(n log k), space O(k).");
    System.out.println();

    run(new int[] {3, 2, 1, 5, 6, 4}, 2);
    run(new int[] {3, 2, 3, 1, 2, 4, 5, 5, 6}, 4);
    run(new int[] {1}, 1);
    run(new int[] {7, 7, 7, 7}, 3);
  }
}
