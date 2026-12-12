package com.codivora.education.backtracking.palindrome;

import java.util.ArrayList;
import java.util.List;

public final class PalindromePartitioning {

  private PalindromePartitioning() {}

  static List<List<String>> partition(String text) {
    List<List<String>> result = new ArrayList<>();
    backtrack(text, 0, new ArrayList<>(), result);
    return result;
  }

  private static void backtrack(
      String text, int start, List<String> path, List<List<String>> result) {
    if (start == text.length()) {
      result.add(new ArrayList<>(path));
      System.out.printf("    end reached -> record %s%n", path);
      return;
    }
    for (int end = start + 1; end <= text.length(); end++) {
      if (!isPalindrome(text, start, end - 1)) {
        continue;
      }
      String piece = text.substring(start, end);
      path.add(piece);
      backtrack(text, end, path, result);
      path.remove(path.size() - 1);
    }
  }

  private static boolean isPalindrome(String text, int left, int right) {
    while (left < right) {
      if (text.charAt(left) != text.charAt(right)) {
        return false;
      }
      left++;
      right--;
    }
    return true;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Palindrome Partitioning (LC 131): cut so every piece is a palindrome ===");
    System.out.println(
        "  choice at each depth = where to cut next; prune if the prefix isn't a palindrome.");
    System.out.println();

    String text = "aab";
    System.out.printf("  input \"%s\" — trace:%n", text);
    List<List<String>> result = partition(text);
    System.out.println("  result: " + result);
    System.out.println();

    String longer = "aabaa";
    System.out.printf("  input \"%s\":%n", longer);
    System.out.println("  result: " + partition(longer));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    single char \"a\" -> " + partition("a"));
    System.out.println("    all same \"aaa\" -> " + partition("aaa"));
  }
}
