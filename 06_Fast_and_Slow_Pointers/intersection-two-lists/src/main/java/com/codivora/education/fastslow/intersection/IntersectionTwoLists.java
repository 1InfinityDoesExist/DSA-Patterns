package com.codivora.education.fastslow.intersection;

public final class IntersectionTwoLists {

  private IntersectionTwoLists() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static Node getIntersection(Node headA, Node headB) {
    Node p = headA;
    Node q = headB;
    int steps = 0;
    while (p != q) {
      p = (p == null) ? headB : p.next;
      q = (q == null) ? headA : q.next;
      steps++;
      System.out.printf("    step=%d p=%s q=%s%n", steps, label(p), label(q));
    }
    return p;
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

  static Node lastNode(Node head) {
    Node node = head;
    while (node.next != null) {
      node = node.next;
    }
    return node;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Intersection of two lists (LC 160): swap heads (O(m+n) time, O(1) space) ===");
    System.out.println("  each pointer walks a+c+b == b+c+a, so they meet at the join.");
    System.out.println();

    Node shared = buildList(new int[] {8, 4, 5});
    Node headA = buildList(new int[] {4, 1});
    Node headB = buildList(new int[] {5, 6, 1});
    lastNode(headA).next = shared;
    lastNode(headB).next = shared;
    System.out.println("  A = 4->1->8->4->5, B = 5->6->1->8->4->5, shared tail from node 8");
    Node meet = getIntersection(headA, headB);
    System.out.println("  intersection = " + label(meet));
    System.out.println();

    System.out.println("  edge no intersection: A = 1->2, B = 3->4 (both hit null together)");
    Node a2 = buildList(new int[] {1, 2});
    Node b2 = buildList(new int[] {3, 4});
    System.out.println("  intersection = " + label(getIntersection(a2, b2)));
    System.out.println();

    System.out.println("  edge identical lists share from the head");
    Node both = buildList(new int[] {9, 9, 9});
    System.out.println("  intersection = " + label(getIntersection(both, both)));
  }
}
