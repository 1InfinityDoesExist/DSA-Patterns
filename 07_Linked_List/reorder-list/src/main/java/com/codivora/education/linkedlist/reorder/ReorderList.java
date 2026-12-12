package com.codivora.education.linkedlist.reorder;

public final class ReorderList {

  private ReorderList() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static void reorder(Node head) {
    if (head == null || head.next == null) {
      return;
    }
    Node slow = head;
    Node fast = head;
    while (fast.next != null && fast.next.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }
    System.out.printf("    middle at node %d -> split and reverse second half%n", slow.value);
    Node second = reverse(slow.next);
    slow.next = null;
    System.out.println("    second half reversed: " + render(second));

    Node first = head;
    while (second != null) {
      Node firstNext = first.next;
      Node secondNext = second.next;
      first.next = second;
      second.next = firstNext;
      System.out.printf("    weave %d then %d%n", first.value, second.value);
      first = firstNext;
      second = secondNext;
    }
  }

  static Node reverse(Node head) {
    Node prev = null;
    Node curr = head;
    while (curr != null) {
      Node next = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;
    }
    return prev;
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
    System.out.println(
        "=== Reorder list (LC 143): L0->Ln->L1->Ln-1->... (O(n) time, O(1) space) ===");
    System.out.println("  compose three tools: find middle, reverse second half, weave.");
    System.out.println();

    System.out.println("  even 1->2->3->4  expect 1->4->2->3");
    Node even = buildList(new int[] {1, 2, 3, 4});
    reorder(even);
    System.out.println("  result = " + render(even));
    System.out.println();

    System.out.println("  odd 1->2->3->4->5  expect 1->5->2->4->3");
    Node odd = buildList(new int[] {1, 2, 3, 4, 5});
    reorder(odd);
    System.out.println("  result = " + render(odd));
    System.out.println();

    System.out.println("  edge two nodes 1->2 (unchanged)");
    Node two = buildList(new int[] {1, 2});
    reorder(two);
    System.out.println("  result = " + render(two));
  }
}
