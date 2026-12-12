package com.codivora.education.linkedlist.addtwo;

public final class AddTwoNumbers {

  private AddTwoNumbers() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static Node addTwoNumbers(Node a, Node b) {
    Node dummy = new Node(-1);
    Node tail = dummy;
    int carry = 0;
    while (a != null || b != null || carry != 0) {
      int left = (a != null) ? a.value : 0;
      int right = (b != null) ? b.value : 0;
      int sum = left + right + carry;
      carry = sum / 10;
      int digit = sum % 10;
      System.out.printf("    %d + %d + carry -> digit=%d, carry=%d%n", left, right, digit, carry);
      tail.next = new Node(digit);
      tail = tail.next;
      a = (a != null) ? a.next : null;
      b = (b != null) ? b.next : null;
    }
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
    System.out.println("=== Add two numbers (LC 2): digits stored least-significant first ===");
    System.out.println("  walk both lists together, carry the overflow, keep a dummy head.");
    System.out.println();

    System.out.println("  342 + 465 as 2->4->3 and 5->6->4, expect 7->0->8 (807)");
    Node a = buildList(new int[] {2, 4, 3});
    Node b = buildList(new int[] {5, 6, 4});
    System.out.println("  sum = " + render(addTwoNumbers(a, b)));
    System.out.println();

    System.out.println("  edge carry grows length: 99 + 1 as 9->9 and 1, expect 0->0->1 (100)");
    Node c = buildList(new int[] {9, 9});
    Node d = buildList(new int[] {1});
    System.out.println("  sum = " + render(addTwoNumbers(c, d)));
    System.out.println();

    System.out.println("  edge different lengths: 7->3 (37) + 6->8->5 (586), expect 3->2->6 (623)");
    Node e = buildList(new int[] {7, 3});
    Node f = buildList(new int[] {6, 8, 5});
    System.out.println("  sum = " + render(addTwoNumbers(e, f)));
  }
}
