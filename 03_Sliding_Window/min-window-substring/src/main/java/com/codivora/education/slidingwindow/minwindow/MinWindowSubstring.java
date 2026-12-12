package com.codivora.education.slidingwindow.minwindow;

import java.util.HashMap;
import java.util.Map;

public final class MinWindowSubstring {

  private MinWindowSubstring() {}

  static String minWindow(String s, String t) {
    if (s.length() < t.length() || t.isEmpty()) {
      return "";
    }
    Map<Character, Integer> need = new HashMap<>();
    for (char c : t.toCharArray()) {
      need.merge(c, 1, Integer::sum);
    }
    int required = need.size();
    int have = 0;
    Map<Character, Integer> window = new HashMap<>();
    int left = 0;
    int bestLen = Integer.MAX_VALUE;
    int bestLeft = 0;
    for (int right = 0; right < s.length(); right++) {
      char c = s.charAt(right);
      window.merge(c, 1, Integer::sum);
      if (need.containsKey(c) && window.get(c).intValue() == need.get(c).intValue()) {
        have++;
      }
      while (have == required) {
        if (right - left + 1 < bestLen) {
          bestLen = right - left + 1;
          bestLeft = left;
          System.out.printf(
              "    new best window [%d..%d]=\"%s\"%n", left, right, s.substring(left, right + 1));
        }
        char leftChar = s.charAt(left);
        window.merge(leftChar, -1, Integer::sum);
        if (need.containsKey(leftChar) && window.get(leftChar) < need.get(leftChar)) {
          have--;
        }
        left++;
      }
    }
    return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestLeft, bestLeft + bestLen);
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Minimum Window Substring (need/have counters, inverted rhythm, O(n)) ===");

    String s = "ADOBECODEBANC";
    String t = "ABC";
    System.out.println("  s=\"" + s + "\" t=\"" + t + "\"");
    System.out.println("  min window = \"" + minWindow(s, t) + "\"");
    System.out.println();

    System.out.println("  edge t longer than s = \"" + minWindow("A", "AA") + "\"");
    System.out.println("  edge no cover = \"" + minWindow("abc", "xyz") + "\"");
    System.out.println("  edge exact match = \"" + minWindow("abc", "cba") + "\"");
    System.out.println(
        "  edge duplicate need \"aa\" in \"aaflslflsassekr\" = \""
            + minWindow("aaflslflsassekr", "aaa")
            + "\"");
  }
}
