package com.codivora.education.heap.scheduler;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.PriorityQueue;

public final class TaskScheduler {

  private TaskScheduler() {}

  static int leastInterval(char[] tasks, int cooldown) {
    int[] counts = new int[26];
    for (char task : tasks) {
      counts[task - 'A']++;
    }
    PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
    for (int i = 0; i < 26; i++) {
      if (counts[i] > 0) {
        heap.offer(new int[] {counts[i], i});
      }
    }
    Deque<int[]> waiting = new ArrayDeque<>();
    int time = 0;
    StringBuilder schedule = new StringBuilder();
    while (!heap.isEmpty() || !waiting.isEmpty()) {
      time++;
      if (!heap.isEmpty()) {
        int[] top = heap.poll();
        schedule.append((char) ('A' + top[1]));
        if (top[0] - 1 > 0) {
          waiting.offer(new int[] {top[0] - 1, top[1], time + cooldown});
        }
      } else {
        schedule.append('_');
      }
      if (!waiting.isEmpty() && waiting.peek()[2] == time) {
        int[] ready = waiting.poll();
        heap.offer(new int[] {ready[0], ready[1]});
      }
    }
    System.out.println("    schedule = " + schedule + "  (_ = idle)");
    return time;
  }

  static void run(char[] tasks, int cooldown) {
    System.out.printf("  leastInterval(%s, cooldown=%d)%n", Arrays.toString(tasks), cooldown);
    System.out.println("  = " + leastInterval(tasks, cooldown));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Task scheduler (LC 621): a max-heap as a greedy scheduler ===");
    System.out.println(
        "  each slot run the most frequent ready task; sent-to-cooldown until time+n.");
    System.out.println(
        "  a ready task returns to the heap; idle slots fill when nothing is ready.");
    System.out.println();

    run(new char[] {'A', 'A', 'A', 'B', 'B', 'B'}, 2);
    run(new char[] {'A', 'A', 'A', 'B', 'B', 'B'}, 0);
    run(new char[] {'A', 'A', 'A', 'A', 'B', 'C', 'D', 'E'}, 2);
    run(new char[] {'A', 'B', 'C', 'D'}, 2);
  }
}
