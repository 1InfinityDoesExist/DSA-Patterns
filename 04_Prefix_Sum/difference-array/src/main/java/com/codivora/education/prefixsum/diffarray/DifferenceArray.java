package com.codivora.education.prefixsum.diffarray;

import java.util.Arrays;

public final class DifferenceArray {

  private final int[] diff;

  DifferenceArray(int size) {
    diff = new int[size + 1];
  }

  void rangeAdd(int left, int right, int value) {
    diff[left] += value;
    diff[right + 1] -= value;
    System.out.printf(
        "    rangeAdd([%d..%d], +%d) -> diff=%s%n", left, right, value, Arrays.toString(diff));
  }

  int[] build() {
    int[] result = new int[diff.length - 1];
    int running = 0;
    for (int i = 0; i < result.length; i++) {
      running += diff[i];
      result[i] = running;
    }
    return result;
  }

  static int[] corpFlightBookings(int[][] bookings, int n) {
    DifferenceArray engine = new DifferenceArray(n);
    for (int[] booking : bookings) {
      engine.rangeAdd(booking[0] - 1, booking[1] - 1, booking[2]);
    }
    return engine.build();
  }

  public static void main(String[] args) {
    System.out.println("=== Difference Array: O(1) range UPDATES, O(n) final build ===");

    DifferenceArray engine = new DifferenceArray(6);
    engine.rangeAdd(1, 3, 5);
    engine.rangeAdd(2, 5, 3);
    engine.rangeAdd(0, 2, -2);
    System.out.println("  final array = " + Arrays.toString(engine.build()));
    System.out.println();

    int[][] bookings = {{1, 2, 10}, {2, 3, 20}, {2, 5, 25}};
    System.out.println("  corp flight bookings (LC 1109) with " + bookings.length + " updates:");
    System.out.println("  seats per flight = " + Arrays.toString(corpFlightBookings(bookings, 5)));
    System.out.println();

    DifferenceArray single = new DifferenceArray(1);
    single.rangeAdd(0, 0, 7);
    System.out.println("  edge single cell = " + Arrays.toString(single.build()));
  }
}
