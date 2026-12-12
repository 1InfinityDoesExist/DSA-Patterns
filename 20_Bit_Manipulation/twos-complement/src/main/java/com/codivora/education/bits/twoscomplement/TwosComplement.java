package com.codivora.education.bits.twoscomplement;

public final class TwosComplement {

  private TwosComplement() {}

  static int negateByComplement(int x) {
    return ~x + 1;
  }

  static int readRawByte(byte b) {
    return b & 0xFF;
  }

  private static String binary32(int n) {
    return String.format("%32s", Integer.toBinaryString(n)).replace(' ', '0');
  }

  public static void main(String[] args) {
    System.out.println("=== Two's Complement: negatives are stored as -x = ~x + 1 ===");
    System.out.println("  the top bit is the sign; there is exactly one representation of zero");
    System.out.println();

    int x = 12;
    System.out.println("   x    = " + binary32(x));
    System.out.println("  ~x    = " + binary32(~x));
    System.out.println("  ~x+1  = " + binary32(~x + 1) + "  = " + (~x + 1));
    System.out.println(
        "  -x    = " + binary32(-x) + "  matches ~x+1? " + (negateByComplement(x) == -x));
    System.out.println();

    System.out.println("  arithmetic >> keeps the sign, logical >>> zero-fills:");
    System.out.println("    -8 >> 1  = " + (-8 >> 1) + "  (sign-preserving divide by 2)");
    System.out.println("    -8 >>> 1 = " + (-8 >>> 1) + "  (raw bit move, huge positive)");
    System.out.println("    why a while(n!=0){n>>=1} over a negative loops forever: sign refills");
    System.out.println();

    System.out.println("  sign-extension widening trap:");
    byte raw = -1;
    System.out.println("    (int) byte -1        = " + (int) raw + "  (all 32 bits set)");
    System.out.println(
        "    byte -1 & 0xFF       = " + readRawByte(raw) + "  (mask to read raw 8 bits)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    Integer.MIN_VALUE has no positive twin: -MIN == MIN? "
            + (negateByComplement(Integer.MIN_VALUE) == Integer.MIN_VALUE));
    System.out.println(
        "    shift counts wrap mod 32: 1 << 32 = " + (1 << 32) + "  (same as 1 << 0)");
    System.out.println("    negate zero: ~0 + 1 = " + negateByComplement(0));
  }
}
