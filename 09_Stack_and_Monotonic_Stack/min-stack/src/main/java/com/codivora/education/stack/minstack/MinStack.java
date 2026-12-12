package com.codivora.education.stack.minstack;

import java.util.ArrayDeque;
import java.util.Deque;

public final class MinStack {

  private final Deque<Integer> main = new ArrayDeque<>();
  private final Deque<Integer> mins = new ArrayDeque<>();

  void push(int x) {
    main.push(x);
    int min = mins.isEmpty() ? x : Math.min(x, mins.peek());
    mins.push(min);
    System.out.printf("    push %d -> main=%s mins=%s%n", x, main, mins);
  }

  int pop() {
    int value = main.pop();
    mins.pop();
    System.out.printf("    pop %d  -> main=%s mins=%s%n", value, main, mins);
    return value;
  }

  int top() {
    return main.peek();
  }

  int getMin() {
    return mins.peek();
  }

  public static void main(String[] args) {
    System.out.println("=== Min-Stack (LC 155): O(1) getMin via a min-so-far snapshot stack ===");
    System.out.println("  each aux entry answers 'what was the min when the stack was this tall?'");
    System.out.println("  pops rewind both stacks together, so history is restored for free.");
    System.out.println();

    MinStack s = new MinStack();
    s.push(5);
    s.push(2);
    s.push(7);
    s.push(1);
    System.out.println("    getMin -> " + s.getMin());
    s.pop();
    System.out.println("    getMin -> " + s.getMin());
    s.pop();
    System.out.println("    top -> " + s.top());
    System.out.println("    getMin -> " + s.getMin());
  }
}
