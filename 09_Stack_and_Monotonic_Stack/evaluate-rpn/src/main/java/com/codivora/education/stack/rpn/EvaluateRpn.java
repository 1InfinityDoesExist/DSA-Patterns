package com.codivora.education.stack.rpn;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public final class EvaluateRpn {

  private EvaluateRpn() {}

  static int evalRpn(String[] tokens) {
    Deque<Integer> stack = new ArrayDeque<>();
    for (String token : tokens) {
      if (isOperator(token)) {
        int b = stack.pop();
        int a = stack.pop();
        int result = apply(a, b, token);
        stack.push(result);
        System.out.printf(
            "    '%s': %d %s %d = %d -> stack=%s%n", token, a, token, b, result, stack);
      } else {
        stack.push(Integer.parseInt(token));
        System.out.printf("    operand %s -> push, stack=%s%n", token, stack);
      }
    }
    return stack.pop();
  }

  private static boolean isOperator(String token) {
    return token.length() == 1 && "+-*/".indexOf(token.charAt(0)) >= 0;
  }

  private static int apply(int a, int b, String op) {
    return switch (op) {
      case "+" -> a + b;
      case "-" -> a - b;
      case "*" -> a * b;
      default -> a / b;
    };
  }

  static void run(String[] tokens) {
    System.out.printf("  evalRpn(%s)%n", Arrays.toString(tokens));
    System.out.println("  = " + evalRpn(tokens));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println("=== Evaluate Reverse Polish Notation (LC 150) ===");
    System.out.println(
        "  operands push; an operator pops the two most recent, applies, pushes back.");
    System.out.println("  no precedence rules needed -- postfix already encodes the order.");
    System.out.println();

    run(new String[] {"2", "1", "+", "3", "*"});
    run(new String[] {"4", "13", "5", "/", "+"});
    run(new String[] {"10", "6", "9", "3", "+", "-11", "*", "/", "*", "17", "+", "5", "+"});
  }
}
