package com.codivora.education.fastslow.middle;

public final class MiddleOfList {

  private MiddleOfList() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static Node secondMiddle(Node head) {
    Node slow = head;
    Node fast = head;
    int tick = 0;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
      tick++;
      System.out.printf("    tick=%d slow=%s fast=%s%n", tick, label(slow), label(fast));
    }
    return slow;
  }

  static Node firstMiddle(Node head) {
    Node slow = head;
    Node fast = head.next;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }
    return slow;
  }

  static String label(Node node) {
    return node == null ? "null" : String.valueOf(node.value);
  }

  static Node buildList(int[] values) {
    Node dummy = new Node(-1);
    Node tail = dummy;
    for (int value : values) {
      tail.next = new Node(value);
      tail = tail.next;
    }
    return dummy.next;
  }

  public static void main(String[] args) {
    System.out.println("=== Middle of list (LC 876) in one pass (O(n) time, O(1) space) ===");

    System.out.println("  odd list 1->2->3->4->5, single middle should be 3");
    Node odd = buildList(new int[] {1, 2, 3, 4, 5});
    System.out.println("  middle = " + secondMiddle(odd).value);
    System.out.println();

    System.out.println("  even list 1->2->3->4->5->6, both-start-head lands on SECOND middle 4");
    Node even = buildList(new int[] {1, 2, 3, 4, 5, 6});
    System.out.println("  second middle = " + secondMiddle(even).value);
    System.out.println();

    System.out.println("  even list 1->2->3->4->5->6, start fast one ahead -> FIRST middle 3");
    Node even2 = buildList(new int[] {1, 2, 3, 4, 5, 6});
    System.out.println("  first middle = " + firstMiddle(even2).value);
    System.out.println();

    System.out.println("  edge single node -> itself");
    Node single = buildList(new int[] {42});
    System.out.println("  middle = " + secondMiddle(single).value);
  }
}
