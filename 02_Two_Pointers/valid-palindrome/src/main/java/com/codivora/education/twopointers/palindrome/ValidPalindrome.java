package com.codivora.education.twopointers.palindrome;

public final class ValidPalindrome {

  private ValidPalindrome() {}

  static boolean isPalindrome(String text) {
    int left = 0;
    int right = text.length() - 1;
    while (left < right) {
      while (left < right && !Character.isLetterOrDigit(text.charAt(left))) {
        left++;
      }
      while (left < right && !Character.isLetterOrDigit(text.charAt(right))) {
        right--;
      }
      char a = Character.toLowerCase(text.charAt(left));
      char b = Character.toLowerCase(text.charAt(right));
      System.out.printf("    compare '%c'(%d) vs '%c'(%d)%n", a, left, b, right);
      if (a != b) {
        return false;
      }
      left++;
      right--;
    }
    return true;
  }

  static boolean isPalindromeAfterOneDeletion(String text) {
    int left = 0;
    int right = text.length() - 1;
    while (left < right) {
      if (text.charAt(left) != text.charAt(right)) {
        return isPlainPalindrome(text, left + 1, right) || isPlainPalindrome(text, left, right - 1);
      }
      left++;
      right--;
    }
    return true;
  }

  private static boolean isPlainPalindrome(String text, int left, int right) {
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
    System.out.println("=== Valid Palindrome (converging pointers with a skip rule, O(n)) ===");

    String first = "A man, a plan, a canal: Panama";
    System.out.println("  \"" + first + "\"");
    System.out.println("  isPalindrome = " + isPalindrome(first));
    System.out.println();

    String second = "race a car";
    System.out.println("  \"" + second + "\"");
    System.out.println("  isPalindrome = " + isPalindrome(second));
    System.out.println();

    System.out.println("  edge empty string = " + isPalindrome(""));
    System.out.println("  edge punctuation only \".,\" = " + isPalindrome(".,"));
    System.out.println();

    System.out.println(
        "  \"abca\" palindrome after one deletion = " + isPalindromeAfterOneDeletion("abca"));
    System.out.println(
        "  \"abc\" palindrome after one deletion = " + isPalindromeAfterOneDeletion("abc"));
  }
}
