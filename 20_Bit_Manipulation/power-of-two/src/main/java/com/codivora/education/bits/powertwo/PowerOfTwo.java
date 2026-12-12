package com.codivora.education.bits.powertwo;

public final class PowerOfTwo {

  private PowerOfTwo() {}

  static boolean isPowerOfTwo(int n) {
    return n > 0 && (n & (n - 1)) == 0;
  }

  public static void main(String[] args) {
    System.out.println("=== Power of Two (LC 231): a power of two has EXACTLY one set bit ===");
    System.out.println("  test: n > 0 && (n & (n-1)) == 0  (clearing the lone bit gives 0)");
    System.out.println();

    int[] samples = {1, 2, 3, 4, 6, 8, 16, 1024};
    for (int n : samples) {
      System.out.println(
          "    "
              + String.format("%5d", n)
              + " = "
              + String.format("%11s", Integer.toBinaryString(n)).replace(' ', '0')
              + " -> "
              + isPowerOfTwo(n));
    }
    System.out.println();

    System.out.println("  edge cases (the x>0 guard matters):");
    System.out.println("    0 (no set bits)          -> " + isPowerOfTwo(0));
    System.out.println("    -8 (negative)            -> " + isPowerOfTwo(-8));
    System.out.println(
        "    Integer.MIN_VALUE        -> "
            + isPowerOfTwo(Integer.MIN_VALUE)
            + "  (one bit set but negative, guard rejects)");
    System.out.println("    largest power 2^30       -> " + isPowerOfTwo(1 << 30));
  }
}
