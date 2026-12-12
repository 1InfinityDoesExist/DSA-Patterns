package com.codivora.education.stack.temperatures;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public final class DailyTemperatures {

  private DailyTemperatures() {}

  static int[] dailyTemperatures(int[] t) {
    int n = t.length;
    int[] ans = new int[n];
    Deque<Integer> stack = new ArrayDeque<>();
    for (int i = 0; i < n; i++) {
      while (!stack.isEmpty() && t[i] > t[stack.peek()]) {
        int day = stack.pop();
        ans[day] = i - day;
        System.out.printf(
            "    day %d (%d) warmer than day %d (%d) -> ans[%d] = %d%n",
            i, t[i], day, t[day], day, i - day);
      }
      stack.push(i);
    }
    return ans;
  }

  static void run(int[] t) {
    System.out.printf("  dailyTemperatures(%s)%n", Arrays.toString(t));
    System.out.println("  = " + Arrays.toString(dailyTemperatures(t)));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Daily Temperatures (LC 739): next-greater with a DISTANCE answer ===");
    System.out.println("  decreasing index stack; on pop ans[day] = i - day (days until warmer).");
    System.out.println("  the answer is a gap, which is exactly why we store indices, not values.");
    System.out.println();

    run(new int[] {73, 74, 75, 71, 69, 72, 76, 73});
    run(new int[] {30, 40, 50, 60});
    run(new int[] {30, 60, 90});
    run(new int[] {90, 80, 70});
  }
}
