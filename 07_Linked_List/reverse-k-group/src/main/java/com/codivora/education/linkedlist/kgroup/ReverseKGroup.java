package com.codivora.education.linkedlist.kgroup;

public final class ReverseKGroup {

  private ReverseKGroup() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static Node reverseKGroup(Node head, int k) {
    Node dummy = new Node(-1);
    dummy.next = head;
    Node groupPrev = dummy;
    while (true) {
      Node kth = kthNode(groupPrev, k);
      if (kth == null) {
        System.out.println("    fewer than k nodes remain -> leave as-is");
        break;
      }
      Node groupNext = kth.next;
      System.out.printf(
          "    reverse group ending at %d, next group starts at %s%n", kth.value, label(groupNext));
      Node prev = groupNext;
      Node curr = groupPrev.next;
      while (curr != groupNext) {
        Node next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
      }
      Node newGroupPrev = groupPrev.next;
      groupPrev.next = kth;
      groupPrev = newGroupPrev;
    }
    return dummy.next;
  }

  static Node kthNode(Node start, int k) {
    Node node = start;
    while (node != null && k > 0) {
      node = node.next;
      k--;
    }
    return node;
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
    System.out.println("=== Reverse nodes in k-groups (LC 25): O(n) time, O(1) space ===");
    System.out.println("  reverse each full block of k; a trailing partial block stays put.");
    System.out.println();

    System.out.println("  1->2->3->4->5, k=2  expect 2->1->4->3->5");
    Node a = buildList(new int[] {1, 2, 3, 4, 5});
    System.out.println("  result = " + render(reverseKGroup(a, 2)));
    System.out.println();

    System.out.println("  1->2->3->4->5, k=3  expect 3->2->1->4->5");
    Node b = buildList(new int[] {1, 2, 3, 4, 5});
    System.out.println("  result = " + render(reverseKGroup(b, 3)));
    System.out.println();

    System.out.println("  edge k=1 (identity): 1->2->3");
    Node c = buildList(new int[] {1, 2, 3});
    System.out.println("  result = " + render(reverseKGroup(c, 1)));
    System.out.println();

    System.out.println("  edge k equals length: 1->2->3->4, k=4  expect 4->3->2->1");
    Node d = buildList(new int[] {1, 2, 3, 4});
    System.out.println("  result = " + render(reverseKGroup(d, 4)));
  }
}
