package com.codivora.education.dp.wordbreak;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class WordBreak {

  private WordBreak() {}

  static boolean memo(String s, List<String> words) {
    Set<String> dictionary = new HashSet<>(words);
    Boolean[] cache = new Boolean[s.length() + 1];
    return memoSolve(s, 0, dictionary, cache);
  }

  private static boolean memoSolve(String s, int start, Set<String> dictionary, Boolean[] cache) {
    if (start == s.length()) {
      return true;
    }
    if (cache[start] != null) {
      return cache[start];
    }
    for (int end = start + 1; end <= s.length(); end++) {
      if (dictionary.contains(s.substring(start, end)) && memoSolve(s, end, dictionary, cache)) {
        cache[start] = true;
        return true;
      }
    }
    cache[start] = false;
    return false;
  }

  static boolean tabulation(String s, List<String> words) {
    Set<String> dictionary = new HashSet<>(words);
    int n = s.length();
    boolean[] dp = new boolean[n + 1];
    dp[0] = true;
    for (int end = 1; end <= n; end++) {
      for (int start = 0; start < end; start++) {
        if (dp[start] && dictionary.contains(s.substring(start, end))) {
          dp[end] = true;
          break;
        }
      }
    }
    return dp[n];
  }

  public static void main(String[] args) {
    System.out.println("=== Word Break (LC 139): can s be split into dictionary words? ===");
    System.out.println("  STATE dp[i]=prefix of length i is segmentable");
    System.out.println("  dp[end]=true if some dp[start] && s[start..end) is a word");
    System.out.println();

    String s = "leetcode";
    List<String> words = List.of("leet", "code");
    System.out.println("  s = " + s + "  dict = " + words);
    int n = s.length();
    Set<String> dictionary = new HashSet<>(words);
    boolean[] dp = new boolean[n + 1];
    dp[0] = true;
    for (int end = 1; end <= n; end++) {
      for (int start = 0; start < end; start++) {
        if (dp[start] && dictionary.contains(s.substring(start, end))) {
          dp[end] = true;
          break;
        }
      }
    }
    System.out.println("    dp = " + Arrays.toString(dp));
    System.out.println("    breakable? " + dp[n] + "  (leet | code)");
    System.out.println();

    System.out.println("  applesenapple with {apple, pen, applepen}:");
    System.out.println("    tabulation = " + tabulation("applepenapple", List.of("apple", "pen")));
    System.out.println("  memo agrees on leetcode: " + memo(s, words));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    empty string          -> " + tabulation("", words));
    System.out.println(
        "    cannot break (LC 140 trap) catsandog / {cats,dog,sand,and,cat} -> "
            + tabulation("catsandog", List.of("cats", "dog", "sand", "and", "cat")));
    System.out.println("    reuse a word aaaa/{a,aa} -> " + tabulation("aaaa", List.of("a", "aa")));
  }
}
