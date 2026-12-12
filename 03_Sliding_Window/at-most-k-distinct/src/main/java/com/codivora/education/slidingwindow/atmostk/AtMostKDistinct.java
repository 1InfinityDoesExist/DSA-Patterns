package com.codivora.education.slidingwindow.atmostk;

import java.util.HashMap;
import java.util.Map;

public final class AtMostKDistinct {

  private AtMostKDistinct() {}

  static int longestWithAtMostKDistinct(String s, int k) {
    Map<Character, Integer> counts = new HashMap<>();
    int left = 0;
    int best = 0;
    for (int right = 0; right < s.length(); right++) {
      counts.merge(s.charAt(right), 1, Integer::sum);
      while (counts.size() > k) {
        char leftChar = s.charAt(left);
        counts.merge(leftChar, -1, Integer::sum);
        if (counts.get(leftChar) == 0) {
          counts.remove(leftChar);
        }
        left++;
      }
      int length = right - left + 1;
      if (length > best) {
        best = length;
      }
      System.out.printf(
          "    right=%d '%c' distinct=%d window=[%d..%d] best=%d%n",
          right, s.charAt(right), counts.size(), left, right, best);
    }
    return best;
  }

  public static void main(String[] args) {
    System.out.println("=== Longest Substring With At Most K Distinct Characters (O(n)) ===");

    String s = "eceba";
    int k = 2;
    System.out.println("  \"" + s + "\" k=" + k + " -> " + longestWithAtMostKDistinct(s, k));
    System.out.println();

    String fruits = "aabacbebebe";
    System.out.println("  \"" + fruits + "\" k=3 -> " + longestWithAtMostKDistinct(fruits, 3));
    System.out.println();

    System.out.println("  edge k=0 -> " + longestWithAtMostKDistinct("abc", 0));
    System.out.println("  edge k >= distinct -> " + longestWithAtMostKDistinct("aabbcc", 9));
  }
}
