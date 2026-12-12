package com.codivora.education.hashing.frequency;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class FrequencyAndSeen {

  private FrequencyAndSeen() {}

  static Map<Character, Integer> frequencyMap(String s) {
    Map<Character, Integer> counts = new LinkedHashMap<>();
    for (char c : s.toCharArray()) {
      counts.merge(c, 1, Integer::sum);
    }
    return counts;
  }

  static boolean containsDuplicate(int[] nums) {
    Set<Integer> seen = new HashSet<>();
    for (int value : nums) {
      if (!seen.add(value)) {
        return true;
      }
    }
    return false;
  }

  static boolean isAnagram(String a, String b) {
    if (a.length() != b.length()) {
      return false;
    }
    Map<Character, Integer> counts = new HashMap<>();
    for (char c : a.toCharArray()) {
      counts.merge(c, 1, Integer::sum);
    }
    for (char c : b.toCharArray()) {
      counts.merge(c, -1, Integer::sum);
      if (counts.get(c) < 0) {
        return false;
      }
    }
    return true;
  }

  static int firstUniqueIndex(String s) {
    Map<Character, Integer> counts = new HashMap<>();
    for (char c : s.toCharArray()) {
      counts.merge(c, 1, Integer::sum);
    }
    for (int i = 0; i < s.length(); i++) {
      if (counts.get(s.charAt(i)) == 1) {
        return i;
      }
    }
    return -1;
  }

  static int majorityElement(int[] nums) {
    Map<Integer, Integer> counts = new HashMap<>();
    int half = nums.length / 2;
    for (int value : nums) {
      int updated = counts.merge(value, 1, Integer::sum);
      if (updated > half) {
        return value;
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    System.out.println("=== Frequency Map & Seen-Before: the hashing one-liners (O(n)) ===");

    String text = "mississippi";
    System.out.println("  frequency of \"" + text + "\" = " + frequencyMap(text));
    System.out.println();

    int[] nums = {1, 2, 3, 1};
    System.out.println(
        "  containsDuplicate " + Arrays.toString(nums) + " = " + containsDuplicate(nums));
    System.out.println(
        "  containsDuplicate [1,2,3,4] = " + containsDuplicate(new int[] {1, 2, 3, 4}));
    System.out.println();

    System.out.println("  isAnagram(\"listen\", \"silent\") = " + isAnagram("listen", "silent"));
    System.out.println("  isAnagram(\"rat\", \"car\") = " + isAnagram("rat", "car"));
    System.out.println();

    System.out.println("  firstUniqueIndex(\"leetcode\") = " + firstUniqueIndex("leetcode"));
    System.out.println("  firstUniqueIndex(\"aabb\") = " + firstUniqueIndex("aabb"));
    System.out.println(
        "  majorityElement([2,2,1,1,1,2,2]) = " + majorityElement(new int[] {2, 2, 1, 1, 1, 2, 2}));
  }
}
