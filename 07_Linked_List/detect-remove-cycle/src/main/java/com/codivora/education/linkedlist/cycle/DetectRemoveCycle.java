package com.codivora.education.linkedlist.cycle;

public final class DetectRemoveCycle {

  private DetectRemoveCycle() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static Node detectCycleStart(Node head) {
    Node slow = head;
    Node fast = head;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
      if (slow == fast) {
        Node walker = head;
        while (walker != slow) {
          walker = walker.next;
          slow = slow.next;
        }
        return walker;
      }
    }
    return null;
  }

  static boolean removeCycle(Node head) {
    Node start = detectCycleStart(head);
    if (start == null) {
      System.out.println("    no cycle to remove");
      return false;
    }
    System.out.printf("    cycle starts at node %d, find the tail that loops back%n", start.value);
    Node tail = start;
    while (tail.next != start) {
      tail = tail.next;
    }
    System.out.printf(
        "    node %d pointed back to %d -> set its next to null%n", tail.value, start.value);
    tail.next = null;
    return true;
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

  static String render(Node head) {
    StringBuilder sb = new StringBuilder();
    for (Node node = head; node != null; node = node.next) {
      sb.append(node.value);
      if (node.next != null) {
        sb.append("->");
      }
    }
    return sb.length() == 0 ? "(empty)" : sb.toString();
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Detect and remove a cycle (LC 142 + unlink): O(n) time, O(1) space ===");

    System.out.println("  1->2->3->4->5->(back to 3)");
    Node cyclic = buildList(new int[] {1, 2, 3, 4, 5}, 2);
    System.out.println("  removed = " + removeCycle(cyclic));
    System.out.println("  list now = " + render(cyclic));
    System.out.println();

    System.out.println("  edge no cycle: 1->2->3");
    Node acyclic = buildList(new int[] {1, 2, 3}, -1);
    System.out.println("  removed = " + removeCycle(acyclic));
    System.out.println("  list now = " + render(acyclic));
    System.out.println();

    System.out.println("  edge cycle at head: 1->2->3->(back to 1)");
    Node headCycle = buildList(new int[] {1, 2, 3}, 0);
    System.out.println("  removed = " + removeCycle(headCycle));
    System.out.println("  list now = " + render(headCycle));
  }
}
