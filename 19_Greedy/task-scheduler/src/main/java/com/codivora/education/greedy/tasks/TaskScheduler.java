package com.codivora.education.greedy.tasks;

import java.util.Arrays;

public final class TaskScheduler {

  private TaskScheduler() {}

  static int leastInterval(char[] tasks, int cooldown) {
    int[] frequency = new int[26];
    for (char task : tasks) {
      frequency[task - 'A']++;
    }
    int maxFrequency = 0;
    for (int f : frequency) {
      maxFrequency = Math.max(maxFrequency, f);
    }
    int countOfMax = 0;
    for (int f : frequency) {
      if (f == maxFrequency) {
        countOfMax++;
      }
    }
    int frame = (maxFrequency - 1) * (cooldown + 1) + countOfMax;
    return Math.max(tasks.length, frame);
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Task Scheduler (LC 621): fill idle gaps around the most frequent task ===");
    System.out.println(
        "  greedy: the rarest schedule is driven by the busiest task; build a frame of");
    System.out.println("  (maxFreq-1) blocks of size (n+1), then add the tasks tied for the max");
    System.out.println();

    char[] tasks = {'A', 'A', 'A', 'B', 'B', 'B'};
    int cooldown = 2;
    System.out.println("  tasks = " + Arrays.toString(tasks) + ", cooldown n = " + cooldown);
    System.out.println(
        "    arrangement A B idle A B idle A B -> length " + leastInterval(tasks, cooldown));
    System.out.println();

    System.out.println("  no cooldown packs tightly:");
    System.out.println("    same tasks, n=0 -> " + leastInterval(tasks, 0) + "  (just the count)");
    System.out.println();

    System.out.println("  many distinct tasks leave no idle time:");
    char[] varied = {'A', 'A', 'A', 'B', 'B', 'B', 'C', 'C', 'C', 'D', 'D', 'E'};
    System.out.println("    " + Arrays.toString(varied) + ", n=2 -> " + leastInterval(varied, 2));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    single task {A}, n=2   -> " + leastInterval(new char[] {'A'}, 2));
    System.out.println(
        "    all same {A,A,A}, n=2  -> " + leastInterval(new char[] {'A', 'A', 'A'}, 2));
    System.out.println(
        "    all distinct {A,B,C}, n=5 -> " + leastInterval(new char[] {'A', 'B', 'C'}, 5));
  }
}
