package com.codivora.education.fastslow.detection;

public final class CycleDetection {

  private CycleDetection() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static boolean hasCycle(Node head) {
    Node slow = head;
    Node fast = head;
    int tick = 0;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
      tick++;
      System.out.printf("    tick=%d slow=%s fast=%s%n", tick, label(slow), label(fast));
      if (slow == fast) {
        System.out.printf("    slow == fast at node %s -> cycle detected%n", label(slow));
        return true;
      }
    }
    System.out.println("    fast reached null -> no cycle");
    return false;
  }

  static String label(Node node) {
    return node == null ? "null" : String.valueOf(node.value);
  }

  static Node buildList(int[] values, int cycleIndex) {
    Node dummy = new Node(-1);
    Node tail = dummy;
    Node cycleTarget = null;
    for (int i = 0; i < values.length; i++) {
      tail.next = new Node(values[i]);
      tail = tail.next;
      if (i == cycleIndex) {
        cycleTarget = tail;
      }
    }
    tail.next = cycleTarget;
    return dummy.next;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Floyd cycle detection (LC 141): slow +1, fast +2 (O(n) time, O(1) space) ===");

    System.out.println("  list 1->2->3->4->5->(back to 3), cycle of length 3");
    Node cyclic = buildList(new int[] {1, 2, 3, 4, 5}, 2);
    System.out.println("  hasCycle = " + hasCycle(cyclic));
    System.out.println();

    System.out.println("  list 1->2->3->4->5->null, no cycle");
    Node acyclic = buildList(new int[] {1, 2, 3, 4, 5}, -1);
    System.out.println("  hasCycle = " + hasCycle(acyclic));
    System.out.println();

    System.out.println("  edge single node -> self loop");
    Node self = buildList(new int[] {7}, 0);
    System.out.println("  hasCycle = " + hasCycle(self));
    System.out.println();

    System.out.println("  edge empty list");
    System.out.println("  hasCycle = " + hasCycle(null));
    System.out.println();

    System.out.println("  note: slow == fast compares REFERENCES, not values -- repeated");
    System.out.println("  values are legal in a list; only the same node twice proves a loop.");
  }
}
