package com.codivora.education.heap.topk;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;

public final class TopKFrequent {

  private TopKFrequent() {}

  static int[] topKFrequent(int[] nums, int k) {
    Map<Integer, Integer> counts = new LinkedHashMap<>();
    for (int x : nums) {
      counts.merge(x, 1, Integer::sum);
    }
    System.out.println("    frequency map = " + counts);

    PriorityQueue<Map.Entry<Integer, Integer>> heap =
        new PriorityQueue<>(Map.Entry.comparingByValue());
    for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
      heap.offer(entry);
      if (heap.size() > k) {
        Map.Entry<Integer, Integer> evicted = heap.poll();
        System.out.printf(
            "    heap over K -> evict weakest %s (count %d)%n",
            evicted.getKey(), evicted.getValue());
      }
    }

    int[] result = new int[k];
    for (int i = k - 1; i >= 0; i--) {
      result[i] = heap.poll().getKey();
    }
    return result;
  }

  static void run(int[] nums, int k) {
    System.out.printf("  topKFrequent(%s, k=%d)%n", Arrays.toString(nums), k);
    System.out.println("  = " + Arrays.toString(topKFrequent(nums, k)));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Top-K frequent (LC 347): frequency map + size-K MIN-heap over counts ===");
    System.out.println(
        "  patterns compose: hashing builds counts, the doorman heap keeps the K best.");
    System.out.println("  O(n log k), better than sorting all the counts.");
    System.out.println();

    run(new int[] {1, 1, 1, 2, 2, 3}, 2);
    run(new int[] {4, 1, -1, 2, -1, 2, 3}, 2);
    run(new int[] {5, 5, 5, 5}, 1);
  }
}
