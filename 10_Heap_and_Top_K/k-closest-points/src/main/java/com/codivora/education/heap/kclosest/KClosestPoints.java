package com.codivora.education.heap.kclosest;

import java.util.Arrays;
import java.util.PriorityQueue;

public final class KClosestPoints {

  private KClosestPoints() {}

  static int[][] kClosest(int[][] points, int k) {
    PriorityQueue<int[]> heap =
        new PriorityQueue<>((a, b) -> Integer.compare(distance(b), distance(a)));
    for (int[] point : points) {
      heap.offer(point);
      if (heap.size() > k) {
        int[] evicted = heap.poll();
        System.out.printf(
            "    heap over K -> evict farthest (%d,%d) dist^2=%d%n",
            evicted[0], evicted[1], distance(evicted));
      }
    }
    int[][] result = new int[heap.size()][];
    int i = 0;
    for (int[] point : heap) {
      result[i] = point;
      i++;
    }
    return result;
  }

  private static int distance(int[] p) {
    return p[0] * p[0] + p[1] * p[1];
  }

  static void run(int[][] points, int k) {
    System.out.printf("  kClosest(%s, k=%d)%n", Arrays.deepToString(points), k);
    System.out.println("  = " + Arrays.deepToString(kClosest(points, k)));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== K closest points to origin (LC 973): size-K MAX-heap by distance ===");
    System.out.println(
        "  keep the K nearest -> a MAX-heap whose root is the farthest kept so far.");
    System.out.println(
        "  a nearer newcomer evicts the root. O(n log k); use Integer.compare (no overflow).");
    System.out.println();

    run(new int[][] {{1, 3}, {-2, 2}}, 1);
    run(new int[][] {{3, 3}, {5, -1}, {-2, 4}}, 2);
    run(new int[][] {{0, 1}, {1, 0}, {2, 2}, {-3, 1}}, 3);
  }
}
