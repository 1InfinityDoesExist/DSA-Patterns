package com.codivora.education.linkedlist.reverse;

public final class ReverseList {

  private ReverseList() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static Node reverseIterative(Node head) {
    Node prev = null;
    Node curr = head;
    while (curr != null) {
      Node next = curr.next;
      curr.next = prev;
      System.out.printf(
          "    move %d: prev=%s curr=%s savedNext=%s%n",
          curr.value, label(prev), label(curr), label(next));
      prev = curr;
      curr = next;
    }
    return prev;
  }

  static Node reverseRecursive(Node head) {
    if (head == null || head.next == null) {
      return head;
    }
    Node newHead = reverseRecursive(head.next);
    head.next.next = head;
    head.next = null;
    return newHead;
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
    System.out.println("=== Reverse a linked list: iterative + recursive (O(n) time) ===");
    System.out.println("  save next FIRST, then rewire -- or you lose the rest of the list.");
    System.out.println();

    System.out.println("  iterative on 1->2->3->4->5");
    Node a = buildList(new int[] {1, 2, 3, 4, 5});
    System.out.println("  reversed = " + render(reverseIterative(a)));
    System.out.println();

    System.out.println("  recursive on 1->2->3->4->5 (O(n) stack)");
    Node b = buildList(new int[] {1, 2, 3, 4, 5});
    System.out.println("  reversed = " + render(reverseRecursive(b)));
    System.out.println();

    System.out.println("  edge single node 9");
    System.out.println("  reversed = " + render(reverseIterative(buildList(new int[] {9}))));
    System.out.println();

    System.out.println("  edge empty list");
    System.out.println("  reversed = " + render(reverseIterative(null)));
  }
}
