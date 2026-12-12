package com.codivora.education.stack.parentheses;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

public final class ValidParentheses {

  private ValidParentheses() {}

  private static final Map<Character, Character> PAIRS = Map.of(')', '(', ']', '[', '}', '{');

  static boolean isValid(String s) {
    Deque<Character> stack = new ArrayDeque<>();
    for (char c : s.toCharArray()) {
      if (c == '(' || c == '[' || c == '{') {
        stack.push(c);
        System.out.printf("    '%c' opener -> push, stack=%s%n", c, stack);
      } else {
        char expected = PAIRS.get(c);
        if (stack.isEmpty()) {
          System.out.printf("    '%c' closer but stack empty -> INVALID%n", c);
          return false;
        }
        char top = stack.pop();
        if (top != expected) {
          System.out.printf(
              "    '%c' closer, top '%c' != expected '%c' -> INVALID%n", c, top, expected);
          return false;
        }
        System.out.printf("    '%c' closer matches '%c' -> pop, stack=%s%n", c, top, stack);
      }
    }
    boolean valid = stack.isEmpty();
    System.out.printf(
        "    end: stack %s -> %s%n", stack, valid ? "empty, VALID" : "leftovers, INVALID");
    return valid;
  }

  static void run(String s) {
    System.out.printf("  isValid(\"%s\")%n", s);
    System.out.println("  = " + isValid(s));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Valid Parentheses (LC 20): LIFO IS the nesting rule ===");
    System.out.println("  push openers; on a closer pop and match; empty at the end = valid.");
    System.out.println("  three fail modes: closer on empty stack, wrong top, leftovers.");
    System.out.println();

    run("([{}])");
    run("()[]{}");
    run("(]");
    run("((");
    run(")");
    run("");
  }
}
