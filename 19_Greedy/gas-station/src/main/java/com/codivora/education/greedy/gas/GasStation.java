package com.codivora.education.greedy.gas;

import java.util.Arrays;

public final class GasStation {

  private GasStation() {}

  static int startStation(int[] gas, int[] cost) {
    int total = 0;
    int tank = 0;
    int start = 0;
    for (int i = 0; i < gas.length; i++) {
      int surplus = gas[i] - cost[i];
      total += surplus;
      tank += surplus;
      if (tank < 0) {
        start = i + 1;
        tank = 0;
      }
    }
    return total >= 0 ? start : -1;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Gas Station (LC 134): feasibility total + restart after worst failure ===");
    System.out.println("  if total surplus >= 0 a valid start exists; the answer is the station");
    System.out.println("  right after the point the running tank last went negative");
    System.out.println();

    int[] gas = {1, 2, 3, 4, 5};
    int[] cost = {3, 4, 5, 1, 2};
    System.out.println("  gas  = " + Arrays.toString(gas));
    System.out.println("  cost = " + Arrays.toString(cost));
    int total = 0;
    int tank = 0;
    int start = 0;
    for (int i = 0; i < gas.length; i++) {
      int surplus = gas[i] - cost[i];
      total += surplus;
      tank += surplus;
      System.out.println(
          "    station "
              + i
              + " surplus="
              + surplus
              + " tank="
              + tank
              + (tank < 0 ? " -> negative, restart at " + (i + 1) : ""));
      if (tank < 0) {
        start = i + 1;
        tank = 0;
      }
    }
    System.out.println("  total surplus = " + total + " (>=0 so feasible), start = " + start);
    System.out.println();

    System.out.println("  why skipping is safe: if the tank died at i, no earlier start in that");
    System.out.println("  window reaches i with more fuel, so none of them work either");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    infeasible gas{2},cost{3}  -> " + startStation(new int[] {2}, new int[] {3}));
    System.out.println(
        "    single feasible {5}/{2}    -> " + startStation(new int[] {5}, new int[] {2}));
    System.out.println(
        "    exactly balanced {2,3}/{3,2} -> " + startStation(new int[] {2, 3}, new int[] {3, 2}));
  }
}
