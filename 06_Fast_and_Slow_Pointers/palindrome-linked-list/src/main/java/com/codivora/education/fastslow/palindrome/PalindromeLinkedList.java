package com.codivora.education.fastslow.palindrome;

public final class PalindromeLinkedList {

  private PalindromeLinkedList() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static boolean isPalindrome(Node head) {
    if (head == null || head.next == null) {
      return true;
    }
    Node slow = head;
    Node fast = head;
    while (fast.next != null && fast.next.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }
    System.out.printf("    middle at node %s, reverse the second half%n", slow.value);
    Node secondHalf = reverse(slow.next);
    System.out.println("    second half reversed: " + render(secondHalf));

    Node front = head;
    Node back = secondHalf;
    boolean palindrome = true;
    while (back != null) {
      System.out.printf("      compare front=%d back=%d%n", front.value, back.value);
      if (front.value != back.value) {
        palindrome = false;
        break;
      }
      front = front.next;
      back = back.next;
    }
    return palindrome;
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
        "=== Palindrome list (LC 234): middle + reverse-half + compare (O(1) space) ===");

    System.out.println("  odd 1->2->3->2->1");
    Node odd = buildList(new int[] {1, 2, 3, 2, 1});
    System.out.println("  isPalindrome = " + isPalindrome(odd));
    System.out.println();

    System.out.println("  even 1->2->2->1");
    Node even = buildList(new int[] {1, 2, 2, 1});
    System.out.println("  isPalindrome = " + isPalindrome(even));
    System.out.println();

    System.out.println("  not a palindrome 1->2->3->4");
    Node no = buildList(new int[] {1, 2, 3, 4});
    System.out.println("  isPalindrome = " + isPalindrome(no));
    System.out.println();

    System.out.println("  edge single node 9");
    System.out.println("  isPalindrome = " + isPalindrome(buildList(new int[] {9})));
  }
}
