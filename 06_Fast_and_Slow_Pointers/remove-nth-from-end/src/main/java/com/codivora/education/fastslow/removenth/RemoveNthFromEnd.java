package com.codivora.education.fastslow.removenth;

public final class RemoveNthFromEnd {

  private RemoveNthFromEnd() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static Node removeNthFromEnd(Node head, int k) {
    Node dummy = new Node(-1);
    dummy.next = head;
    Node lead = dummy;
    Node trail = dummy;
    for (int i = 0; i < k; i++) {
      lead = lead.next;
      System.out.printf("    advance lead step %d -> %s%n", i + 1, label(lead));
    }
    while (lead.next != null) {
      lead = lead.next;
      trail = trail.next;
      System.out.printf("    lockstep lead=%s trail=%s%n", label(lead), label(trail));
    }
    System.out.printf("    unlink trail.next (node %s)%n", label(trail.next));
    trail.next = trail.next.next;
    return dummy.next;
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
    System.out.println(
        "=== Remove k-th from end (LC 19): fixed-gap cousin (O(n) time, O(1) space) ===");

    System.out.println("  list 1->2->3->4->5, remove k=2 from end (node 4)");
    Node list = buildList(new int[] {1, 2, 3, 4, 5});
    Node result = removeNthFromEnd(list, 2);
    System.out.println("  result = " + render(result));
    System.out.println();

    System.out.println("  edge remove the HEAD: 1->2->3, k=3 (dummy makes this ordinary)");
    Node headRemoval = buildList(new int[] {1, 2, 3});
    System.out.println("  result = " + render(removeNthFromEnd(headRemoval, 3)));
    System.out.println();

    System.out.println("  edge remove the TAIL: 1->2->3, k=1");
    Node tailRemoval = buildList(new int[] {1, 2, 3});
    System.out.println("  result = " + render(removeNthFromEnd(tailRemoval, 1)));
    System.out.println();

    System.out.println("  edge single node: 7, k=1 -> empty");
    Node single = buildList(new int[] {7});
    System.out.println("  result = " + render(removeNthFromEnd(single, 1)));
  }
}
