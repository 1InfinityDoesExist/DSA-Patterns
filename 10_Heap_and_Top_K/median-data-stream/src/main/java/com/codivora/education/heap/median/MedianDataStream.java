package com.codivora.education.heap.median;

import java.util.Collections;
import java.util.PriorityQueue;

public final class MedianDataStream {

  private final PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder());
  private final PriorityQueue<Integer> hi = new PriorityQueue<>();

  void addNum(int num) {
    lo.offer(num);
    hi.offer(lo.poll());
    if (hi.size() > lo.size()) {
      lo.offer(hi.poll());
    }
    System.out.printf(
        "    add %d -> lo(max-heap)=%s hi(min-heap)=%s median=%s%n", num, lo, hi, findMedian());
  }

  double findMedian() {
    if (lo.size() > hi.size()) {
      return lo.peek();
    }
    return (lo.peek() + hi.peek()) / 2.0;
  }

  public static void main(String[] args) {
    System.out.println("=== Median from a data stream (LC 295): two heaps guarding the middle ===");
    System.out.println(
        "  lo is a MAX-heap of the smaller half, hi is a MIN-heap of the larger half.");
    System.out.println(
        "  unconditional 3-step add: push lo, move lo's max to hi, rebalance if hi bigger.");
    System.out.println("  median = lo root (odd count) or the mean of both roots (even).");
    System.out.println();

    MedianDataStream stream = new MedianDataStream();
    for (int num : new int[] {5, 2, 8, 1, 9, 3}) {
      stream.addNum(num);
    }
  }
}
