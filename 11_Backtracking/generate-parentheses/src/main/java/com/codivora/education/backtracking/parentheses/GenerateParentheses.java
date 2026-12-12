package com.codivora.education.backtracking.parentheses;

import java.util.ArrayList;
import java.util.List;

public final class GenerateParentheses {

  private GenerateParentheses() {}

  static List<String> generate(int n) {
    List<String> result = new ArrayList<>();
    backtrack(new StringBuilder(), 0, 0, n, result);
    return result;
  }

  private static void backtrack(
      StringBuilder path, int open, int close, int n, List<String> result) {
    if (path.length() == 2 * n) {
      result.add(path.toString());
      System.out.printf("    complete -> record %s%n", path);
      return;
    }
    if (open < n) {
      path.append('(');
      backtrack(path, open + 1, close, n, result);
      path.deleteCharAt(path.length() - 1);
    }
    if (close < open) {
      path.append(')');
      backtrack(path, open, close + 1, n, result);
      path.deleteCharAt(path.length() - 1);
    }
  }

  public static void main(String[] args) {
    System.out.println("=== Generate Parentheses (LC 22): two pruning rules do all the work ===");
    System.out.println("  add '(' only while open < n; add ')' only while close < open.");
    System.out.println("  these invariants guarantee every generated string is balanced.");
    System.out.println();

    int n = 3;
    System.out.printf("  n=%d — trace:%n", n);
    List<String> result = generate(n);
    System.out.println("  result (" + result.size() + " = Catalan(3)): " + result);
    System.out.println();

    System.out.println("  counts follow the Catalan numbers:");
    for (int k = 0; k <= 4; k++) {
      System.out.printf("    n=%d -> %d combination(s)%n", k, generate(k).size());
    }
  }
}
