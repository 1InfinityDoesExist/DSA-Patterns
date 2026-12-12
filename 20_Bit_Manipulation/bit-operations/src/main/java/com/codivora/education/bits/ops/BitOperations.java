package com.codivora.education.bits.ops;

public final class BitOperations {

  private BitOperations() {}

  static boolean getBit(int n, int i) {
    return (n & (1 << i)) != 0;
  }

  static int setBit(int n, int i) {
    return n | (1 << i);
  }

  static int clearBit(int n, int i) {
    return n & ~(1 << i);
  }

  static int toggleBit(int n, int i) {
    return n ^ (1 << i);
  }

  static String binary(int n) {
    return String.format("%8s", Integer.toBinaryString(n & 0xFF)).replace(' ', '0');
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Bit Operations: an int is a set of flags, check/set/clear/toggle bit i ===");
    System.out.println("  GET n & (1<<i)   SET n | (1<<i)   CLEAR n & ~(1<<i)   TOGGLE n ^ (1<<i)");
    System.out.println();

    int n = 0b0101010;
    System.out.println("  start n = " + binary(n) + " (" + n + ")");
    System.out.println();

    System.out.println("  GET each bit 0..6:");
    for (int i = 6; i >= 0; i--) {
      System.out.print(getBit(n, i) ? "1" : "0");
    }
    System.out.println();
    System.out.println();

    int afterSet = setBit(n, 0);
    System.out.println("  SET bit 0    -> " + binary(afterSet) + " (" + afterSet + ")");
    int afterClear = clearBit(n, 1);
    System.out.println("  CLEAR bit 1  -> " + binary(afterClear) + " (" + afterClear + ")");
    int afterToggle = toggleBit(n, 6);
    System.out.println("  TOGGLE bit 6 -> " + binary(afterToggle) + " (" + afterToggle + ")");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    set an already-set bit (idempotent): " + binary(setBit(n, 1)));
    System.out.println("    clear an already-clear bit:          " + binary(clearBit(n, 0)));
    System.out.println(
        "    toggle twice restores original:      " + (toggleBit(toggleBit(n, 3), 3) == n));
    System.out.println(
        "    x & 1 tests odd/even: 42 -> "
            + ((42 & 1) == 1 ? "odd" : "even")
            + ", 7 -> "
            + ((7 & 1) == 1 ? "odd" : "even"));
  }
}
