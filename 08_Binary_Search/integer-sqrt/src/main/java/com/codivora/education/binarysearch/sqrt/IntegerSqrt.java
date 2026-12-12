package com.codivora.education.binarysearch.sqrt;

public final class IntegerSqrt {

  private IntegerSqrt() {}

  static int mySqrt(int x) {
    if (x < 2) {
      return x;
    }
    int lo = 1;
    int hi = x;
    int ans = 1;
    while (lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      long square = (long) mid * mid;
      boolean feasible = square <= x;
      System.out.printf(
          "    mid=%d -> mid*mid=%d %s %d%n",
          mid, square, feasible ? "<= (feasible, record)" : "> (too big)", x);
      if (feasible) {
        ans = mid;
        lo = mid + 1;
      } else {
        hi = mid - 1;
      }
    }
    return ans;
  }

  static void run(int x) {
    System.out.printf("  mySqrt(%d):%n", x);
    System.out.println("  = " + mySqrt(x));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Integer sqrt (LC 69): keep the LAST feasible m where m*m <= x ===");
    System.out.println("  mirror of Koko -- feasibility flips true..false, so keep last true.");
    System.out.println("  overflow guard: cast mid*mid to long; the CHECK overflows before lo+hi.");
    System.out.println();

    run(17);
    run(8);
    run(1);
    run(0);
    run(2147395600);
  }
}
