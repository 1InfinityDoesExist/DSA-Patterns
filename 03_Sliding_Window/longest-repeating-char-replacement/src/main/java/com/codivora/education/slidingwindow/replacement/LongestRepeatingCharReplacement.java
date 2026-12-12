package com.codivora.education.slidingwindow.replacement;

public final class LongestRepeatingCharReplacement {

  private LongestRepeatingCharReplacement() {}

  static int characterReplacement(String s, int k) {
    int[] counts = new int[26];
    int left = 0;
    int maxFreq = 0;
    int best = 0;
    for (int right = 0; right < s.length(); right++) {
      counts[s.charAt(right) - 'A']++;
      maxFreq = Math.max(maxFreq, counts[s.charAt(right) - 'A']);
      int windowSize = right - left + 1;
      if (windowSize - maxFreq > k) {
        counts[s.charAt(left) - 'A']--;
        left++;
        windowSize--;
      }
      if (windowSize > best) {
        best = windowSize;
      }
      System.out.printf(
          "    right=%d '%c' window=[%d..%d] maxFreq=%d replacements=%d best=%d%n",
          right, s.charAt(right), left, right, maxFreq, (right - left + 1) - maxFreq, best);
    }
    return best;
  }

  public static void main(String[] args) {
    System.out.println("=== Longest Repeating Character Replacement (maxFreq window, O(n)) ===");

    String first = "AABABBA";
    int k = 1;
    System.out.println("  \"" + first + "\" k=" + k + " -> " + characterReplacement(first, k));
    System.out.println();

    String second = "ABBB";
    System.out.println("  \"" + second + "\" k=2 -> " + characterReplacement(second, 2));
    System.out.println();

    System.out.println("  edge k=0 \"AAAA\" -> " + characterReplacement("AAAA", 0));
    System.out.println("  edge k >= length \"ABCD\" k=4 -> " + characterReplacement("ABCD", 4));
  }
}
