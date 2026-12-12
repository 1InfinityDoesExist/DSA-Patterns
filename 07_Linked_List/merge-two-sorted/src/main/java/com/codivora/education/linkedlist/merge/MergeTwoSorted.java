package com.codivora.education.linkedlist.merge;

public final class MergeTwoSorted {

  private MergeTwoSorted() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static Node merge(Node a, Node b) {
    Node dummy = new Node(-1);
    Node tail = dummy;
    while (a != null && b != null) {
      if (a.value <= b.value) {
        System.out.printf("    take %d from A%n", a.value);
        tail.next = a;
        a = a.next;
      } else {
        System.out.printf("    take %d from B%n", b.value);
        tail.next = b;
        b = b.next;
      }
      tail = tail.next;
    }
    tail.next = (a != null) ? a : b;
    System.out.println("    one list drained -> append the remaining tail");
    return dummy.next;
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
    System.out.println("=== Merge two sorted lists (LC 21): dummy head + splice (O(m+n) time) ===");

    System.out.println("  A = 1->3->5, B = 2->4->6");
    Node a = buildList(new int[] {1, 3, 5});
    Node b = buildList(new int[] {2, 4, 6});
    System.out.println("  merged = " + render(merge(a, b)));
    System.out.println();

    System.out.println("  edge one empty: A = (empty), B = 2->4");
    System.out.println("  merged = " + render(merge(null, buildList(new int[] {2, 4}))));
    System.out.println();

    System.out.println("  edge disjoint ranges: A = 1->2, B = 8->9");
    Node c = buildList(new int[] {1, 2});
    Node d = buildList(new int[] {8, 9});
    System.out.println("  merged = " + render(merge(c, d)));
    System.out.println();

    System.out.println("  edge equal values: A = 2->2, B = 2->2 (stable, A first)");
    Node e = buildList(new int[] {2, 2});
    Node f = buildList(new int[] {2, 2});
    System.out.println("  merged = " + render(merge(e, f)));
  }
}
