package com.codivora.education.arrays.rotation;

import java.util.Arrays;

public final class ArrayRotation {

  private ArrayRotation() {}

  static void rotateRight(int[] arr, int k) {
    int n = arr.length;
    if (n == 0) {
      return;
    }
    k %= n;
    System.out.printf("  rotate right by k=%d on %s%n", k, Arrays.toString(arr));
    reverse(arr, 0, n - 1);
    System.out.println("    1. reverse all      -> " + Arrays.toString(arr));
    reverse(arr, 0, k - 1);
    System.out.println("    2. reverse first k  -> " + Arrays.toString(arr));
    reverse(arr, k, n - 1);
    System.out.println("    3. reverse the rest -> " + Arrays.toString(arr));
  }

  private static void reverse(int[] arr, int from, int to) {
    while (from < to) {
      int tmp = arr[from];
      arr[from] = arr[to];
      arr[to] = tmp;
      from++;
      to--;
    }
  }

  static void reverseWords(char[] sentence) {
    int n = sentence.length;
    reverseChars(sentence, 0, n - 1);
    int start = 0;
    for (int i = 0; i <= n; i++) {
      if (i == n || sentence[i] == ' ') {
        reverseChars(sentence, start, i - 1);
        start = i + 1;
      }
    }
  }

  private static void reverseChars(char[] chars, int from, int to) {
    while (from < to) {
      char tmp = chars[from];
      chars[from] = chars[to];
      chars[to] = tmp;
      from++;
      to--;
    }
  }

  public static void main(String[] args) {
    System.out.println("=== Array Rotation via the Reversal Trick (O(n) time, O(1) space) ===");

    int[] arr = {1, 2, 3, 4, 5, 6, 7};
    rotateRight(arr, 3);
    System.out.println("  result = " + Arrays.toString(arr));
    System.out.println();

    int[] wrap = {1, 2, 3};
    rotateRight(wrap, 5);
    System.out.println("  edge k>n (k=5,n=3 -> effective 2) = " + Arrays.toString(wrap));
    System.out.println();

    int[] noop = {9, 8, 7};
    rotateRight(noop, 3);
    System.out.println("  edge k==n no-op = " + Arrays.toString(noop));
    System.out.println();

    char[] sentence = "the quick brown fox".toCharArray();
    reverseWords(sentence);
    System.out.println(
        "  reverse-words: \"the quick brown fox\" -> \"" + new String(sentence) + "\"");
  }
}
