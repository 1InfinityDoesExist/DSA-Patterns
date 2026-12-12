package com.codivora.education.greedy.knapsack;

import java.util.Arrays;

public final class FractionalKnapsack {

  private FractionalKnapsack() {}

  static double maxValue(int[] value, int[] weight, int capacity) {
    Integer[] order = new Integer[value.length];
    for (int i = 0; i < order.length; i++) {
      order[i] = i;
    }
    Arrays.sort(
        order,
        (a, b) -> Double.compare((double) value[b] / weight[b], (double) value[a] / weight[a]));
    double total = 0;
    int remaining = capacity;
    for (int i : order) {
      if (remaining == 0) {
        break;
      }
      int take = Math.min(weight[i], remaining);
      total += (double) value[i] * take / weight[i];
      remaining -= take;
    }
    return total;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Fractional Knapsack: ratio-greedy IS provably optimal (items divisible) ===");
    System.out.println(
        "  greedy: fill by descending value/weight ratio, slice the last item to fit");
    System.out.println();

    int[] value = {60, 100, 120};
    int[] weight = {10, 20, 30};
    String[] names = {"A", "B", "C"};
    int capacity = 50;
    System.out.println("  items (value,weight): A(60,10) B(100,20) C(120,30), capacity 50");
    for (int i = 0; i < value.length; i++) {
      System.out.println("    " + names[i] + " ratio = " + (double) value[i] / weight[i]);
    }
    System.out.println("    take A fully, B fully (30 used, value 160), then 20/30 of C (+80)");
    System.out.println("    max value = " + maxValue(value, weight, capacity));
    System.out.println();

    System.out.println("  CONTRAST with 0/1 knapsack on the SAME items (no slicing allowed):");
    System.out.println(
        "    0/1 optimal = 220 (B + C), fractional = "
            + maxValue(value, weight, capacity)
            + " (A + B + slice of C)");
    System.out.println("    same ratio idea, opposite verdict: the CONSTRAINT decides");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    capacity 0            -> " + maxValue(value, weight, 0));
    System.out.println("    capacity fits all     -> " + maxValue(value, weight, 100));
    System.out.println(
        "    single item, partial  -> "
            + maxValue(new int[] {50}, new int[] {10}, 4)
            + "  (4/10 of value 50)");
  }
}
