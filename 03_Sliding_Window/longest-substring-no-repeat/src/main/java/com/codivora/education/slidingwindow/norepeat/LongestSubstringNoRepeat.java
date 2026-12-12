package com.codivora.education.slidingwindow.norepeat;

import java.util.HashMap;
import java.util.Map;

public final class LongestSubstringNoRepeat {

  private LongestSubstringNoRepeat() {}

  static int lengthOfLongest(String s) {
    Map<Character, Integer> lastSeen = new HashMap<>();
    int left = 0;
    int best = 0;
    String bestWindow = "";
    for (int right = 0; right < s.length(); right++) {
      char c = s.charAt(right);
      if (lastSeen.containsKey(c) && lastSeen.get(c) >= left) {
        left = lastSeen.get(c) + 1;
      }
      lastSeen.put(c, right);
      int length = right - left + 1;
      if (length > best) {
        best = length;
        bestWindow = s.substring(left, right + 1);
      }
      System.out.printf(
          "    right=%d '%c' window=[%d..%d] len=%d best=%d%n",
          right, c, left, right, length, best);
    }
    System.out.println("    longest window = \"" + bestWindow + "\"");
    return best;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Longest Substring Without Repeating Characters (variable window, O(n)) ===");

    String first = "abcabcbb";
    System.out.println("  \"" + first + "\" -> " + lengthOfLongest(first));
    System.out.println();

    String second = "bbbbb";
    System.out.println("  \"" + second + "\" -> " + lengthOfLongest(second));
    System.out.println();

    String third = "pwwkew";
    System.out.println("  \"" + third + "\" -> " + lengthOfLongest(third));
    System.out.println();

    System.out.println("  edge empty -> " + lengthOfLongest(""));
    System.out.println(
        "  edge \"abba\" (left must not move backwards) -> " + lengthOfLongest("abba"));
  }
}
