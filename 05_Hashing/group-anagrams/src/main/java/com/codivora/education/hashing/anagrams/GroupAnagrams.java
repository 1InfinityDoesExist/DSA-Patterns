package com.codivora.education.hashing.anagrams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GroupAnagrams {

  private GroupAnagrams() {}

  static List<List<String>> groupBySortedKey(String[] words) {
    Map<String, List<String>> groups = new HashMap<>();
    for (String word : words) {
      char[] chars = word.toCharArray();
      Arrays.sort(chars);
      String key = new String(chars);
      groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
      System.out.printf("    \"%s\" -> key \"%s\"%n", word, key);
    }
    return new ArrayList<>(groups.values());
  }

  static String countingKey(String word) {
    int[] counts = new int[26];
    for (char c : word.toCharArray()) {
      counts[c - 'a']++;
    }
    StringBuilder key = new StringBuilder();
    for (int i = 0; i < 26; i++) {
      key.append('#').append(counts[i]);
    }
    return key.toString();
  }

  public static void main(String[] args) {
    System.out.println("=== Group Anagrams: grouping by a canonical key (O(n * k log k)) ===");

    String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
    System.out.println("  input = " + Arrays.toString(words));
    System.out.println("  groups = " + groupBySortedKey(words));
    System.out.println();

    System.out.println("  counting key for \"aabb\" = " + countingKey("aabb"));
    System.out.println(
        "  counting key for \"bbaa\" = "
            + countingKey("bbaa")
            + "  (same key -> same group in O(k))");
    System.out.println();

    String[] singles = {"abc"};
    System.out.println("  edge single word = " + groupBySortedKey(singles));
    String[] empties = {"", ""};
    System.out.println("  edge empty strings group = " + groupBySortedKey(empties));
  }
}
