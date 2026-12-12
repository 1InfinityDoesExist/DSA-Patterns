package com.codivora.education.binarysearch.koko;

import java.util.Arrays;

public final class KokoBananas {

  private KokoBananas() {}

  static long hoursNeeded(int[] piles, int speed) {
    long hours = 0;
    for (int pile : piles) {
      hours += (pile + speed - 1L) / speed;
    }
    return hours;
  }

  static int minEatingSpeed(int[] piles, int h) {
    int lo = 1;
    int hi = Arrays.stream(piles).max().getAsInt();
    int ans = hi;
    while (lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      long hours = hoursNeeded(piles, mid);
      boolean feasible = hours <= h;
      System.out.printf(
          "    speed=%d -> hours=%d %s (h=%d)%n",
          mid, hours, feasible ? "<= FEASIBLE" : "> too slow", h);
      if (feasible) {
        ans = mid;
        hi = mid - 1;
      } else {
        lo = mid + 1;
      }
    }
    return ans;
  }

  static int shipWithinDays(int[] weights, int days) {
    int lo = Arrays.stream(weights).max().getAsInt();
    int hi = Arrays.stream(weights).sum();
    int ans = hi;
    while (lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      int need = 1;
      int load = 0;
      for (int w : weights) {
        if (load + w > mid) {
          need++;
          load = 0;
        }
        load += w;
      }
      boolean feasible = need <= days;
      System.out.printf(
          "    capacity=%d -> days=%d %s (limit=%d)%n",
          mid, need, feasible ? "<= FEASIBLE" : "> too small", days);
      if (feasible) {
        ans = mid;
        hi = mid - 1;
      } else {
        lo = mid + 1;
      }
    }
    return ans;
  }

  public static void main(String[] args) {
    System.out.println("=== Binary search ON THE ANSWER: monotonic feasibility predicate ===");
    System.out.println(
        "  no array to search -- the ANSWERS form a false..true line, find the flip.");
    System.out.println();

    int[] piles = {3, 6, 7, 11};
    System.out.printf(
        "  Koko (LC 875): piles=%s h=8, speeds range [1..%d]%n",
        Arrays.toString(piles), Arrays.stream(piles).max().getAsInt());
    System.out.println("  minEatingSpeed = " + minEatingSpeed(piles, 8));
    System.out.println();

    int[] piles2 = {30, 11, 23, 4, 20};
    System.out.printf("  Koko: piles=%s h=5%n", Arrays.toString(piles2));
    System.out.println("  minEatingSpeed = " + minEatingSpeed(piles2, 5));
    System.out.println();

    int[] weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
    System.out.printf(
        "  Ship packages (LC 1011): weights=%s days=5, range [%d..%d]%n",
        Arrays.toString(weights),
        Arrays.stream(weights).max().getAsInt(),
        Arrays.stream(weights).sum());
    System.out.println("  shipWithinDays = " + shipWithinDays(weights, 5));
  }
}
