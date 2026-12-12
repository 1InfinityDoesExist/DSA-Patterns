package com.codivora.education.bits.lowestbit;

public final class LowestSetBit {

  private LowestSetBit() {}

  static int lowestSetBit(int n) {
    return n & -n;
  }

  static int clearLowestSetBit(int n) {
    return n & (n - 1);
  }

  private static String binary(int n) {
    return String.format("%8s", Integer.toBinaryString(n & 0xFF)).replace(' ', '0');
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Lowest Set Bit: x & -x isolates the lowest 1 (two's complement aligns it) ===");
    System.out.println(
        "  -x = ~x + 1 keeps the lowest set bit aligned in both x and -x, AND keeps only it");
    System.out.println();

    int x = 12;
    System.out.println("   x   = " + binary(x) + " (" + x + ")");
    System.out.println("  -x   = " + binary(-x) + " (" + -x + ")");
    System.out.println("  x&-x = " + binary(lowestSetBit(x)) + " (" + lowestSetBit(x) + ")");
    System.out.println();

    int[] samples = {1, 2, 6, 12, 40, 48};
    System.out.println("  lowest set bit of each:");
    for (int n : samples) {
      System.out.println(
          "    " + String.format("%3d", n) + " (" + binary(n) + ") -> " + lowestSetBit(n));
    }
    System.out.println();

    System.out.println("  contrast: x & (x-1) CLEARS the lowest set bit instead of isolating it");
    System.out.println(
        "    12 & 11 = " + clearLowestSetBit(12) + " (" + binary(clearLowestSetBit(12)) + ")");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    x = 0            -> " + lowestSetBit(0) + "  (no set bit)");
    System.out.println("    x = 1            -> " + lowestSetBit(1));
    System.out.println("    single-bit 16    -> " + lowestSetBit(16) + "  (isolates itself)");
    System.out.println(
        "    matches Integer.lowestOneBit(12)? " + (lowestSetBit(12) == Integer.lowestOneBit(12)));
  }
}
