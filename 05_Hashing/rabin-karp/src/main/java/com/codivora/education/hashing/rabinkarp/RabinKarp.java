package com.codivora.education.hashing.rabinkarp;

import java.util.ArrayList;
import java.util.List;

public final class RabinKarp {

  private static final int BASE = 256;
  private static final int MODULUS = 1_000_000_007;

  private RabinKarp() {}

  static List<Integer> findMatches(String text, String pattern) {
    List<Integer> matches = new ArrayList<>();
    int n = text.length();
    int m = pattern.length();
    if (m == 0 || m > n) {
      return matches;
    }
    long patternHash = 0;
    long windowHash = 0;
    long highPower = 1;
    for (int i = 0; i < m - 1; i++) {
      highPower = (highPower * BASE) % MODULUS;
    }
    for (int i = 0; i < m; i++) {
      patternHash = (patternHash * BASE + pattern.charAt(i)) % MODULUS;
      windowHash = (windowHash * BASE + text.charAt(i)) % MODULUS;
    }
    for (int start = 0; start + m <= n; start++) {
      if (windowHash == patternHash && text.regionMatches(start, pattern, 0, m)) {
        matches.add(start);
        System.out.printf("    match at index %d (hash %d verified)%n", start, windowHash);
      } else if (windowHash == patternHash) {
        System.out.printf("    hash collision at %d, verify rejected%n", start);
      }
      if (start + m < n) {
        windowHash = (windowHash - text.charAt(start) * highPower % MODULUS + MODULUS) % MODULUS;
        windowHash = (windowHash * BASE + text.charAt(start + m)) % MODULUS;
      }
    }
    return matches;
  }

  public static void main(String[] args) {
    System.out.println("=== Rabin-Karp: rolling hash for substring search (avg O(n + m)) ===");

    String text = "abracadabra";
    String pattern = "abra";
    System.out.println("  text=\"" + text + "\" pattern=\"" + pattern + "\"");
    System.out.println("  matches = " + findMatches(text, pattern));
    System.out.println();

    String repeated = "aaaaa";
    System.out.println("  text=\"" + repeated + "\" pattern=\"aa\"");
    System.out.println("  matches = " + findMatches(repeated, "aa"));
    System.out.println();

    System.out.println("  edge pattern absent = " + findMatches("hello world", "xyz"));
    System.out.println("  edge pattern longer than text = " + findMatches("hi", "hello"));
  }
}
