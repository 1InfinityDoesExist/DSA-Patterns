package com.codivora.education.fastslow.happy;

public final class HappyNumber {

  private HappyNumber() {}

  static int squareDigitSum(int n) {
    int sum = 0;
    while (n > 0) {
      int digit = n % 10;
      sum += digit * digit;
      n /= 10;
    }
    return sum;
  }

  static boolean isHappy(int n) {
    int slow = n;
    int fast = n;
    System.out.printf("    start n=%d%n", n);
    do {
      slow = squareDigitSum(slow);
      fast = squareDigitSum(squareDigitSum(fast));
      System.out.printf("      slow=%d fast=%d%n", slow, fast);
    } while (slow != fast);
    boolean happy = slow == 1;
    System.out.printf("    slow == fast at %d -> %s%n", slow, happy ? "reached 1" : "loop");
    return happy;
  }

  public static void main(String[] args) {
    System.out.println("=== Happy number (LC 202): Floyd on a value sequence (O(1) space) ===");
    System.out.println("  the digit-square sequence is a hidden linked list: tail + cycle.");
    System.out.println();

    System.out.println("  n=19 : 19->82->68->100->1 (happy)");
    System.out.println("  isHappy(19) = " + isHappy(19));
    System.out.println();

    System.out.println("  n=2 : falls into the ring 4->16->37->58->89->145->42->20->4 (not happy)");
    System.out.println("  isHappy(2) = " + isHappy(2));
    System.out.println();

    System.out.println("  edge n=1 : already happy");
    System.out.println("  isHappy(1) = " + isHappy(1));
    System.out.println();

    System.out.println("  n=7 : 7->49->97->130->10->1 (happy)");
    System.out.println("  isHappy(7) = " + isHappy(7));
  }
}
