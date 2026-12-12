package com.codivora.education.stack.decode;

import java.util.ArrayDeque;
import java.util.Deque;

public final class DecodeString {

  private DecodeString() {}

  static String decode(String s) {
    Deque<Integer> counts = new ArrayDeque<>();
    Deque<StringBuilder> segments = new ArrayDeque<>();
    StringBuilder current = new StringBuilder();
    int count = 0;
    for (char c : s.toCharArray()) {
      if (Character.isDigit(c)) {
        count = count * 10 + (c - '0');
      } else if (c == '[') {
        counts.push(count);
        segments.push(current);
        System.out.printf("    '[' -> push count %d and segment \"%s\"%n", count, current);
        count = 0;
        current = new StringBuilder();
      } else if (c == ']') {
        int repeat = counts.pop();
        StringBuilder previous = segments.pop();
        String expanded = current.toString().repeat(repeat);
        previous.append(expanded);
        System.out.printf("    ']' -> repeat \"%s\" x%d -> \"%s\"%n", current, repeat, previous);
        current = previous;
      } else {
        current.append(c);
      }
    }
    return current.toString();
  }

  static void run(String s) {
    System.out.printf("  decode(\"%s\")%n", s);
    System.out.println("  = " + decode(s));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Decode String (LC 394): two stacks for nested repeats ===");
    System.out.println("  on '[' push the pending count and the built-so-far segment, reset both.");
    System.out.println(
        "  on ']' pop, repeat the current segment, and append it back to the parent.");
    System.out.println();

    run("3[a]2[bc]");
    run("3[a2[c]]");
    run("2[abc]3[cd]ef");
    run("abc");
  }
}
