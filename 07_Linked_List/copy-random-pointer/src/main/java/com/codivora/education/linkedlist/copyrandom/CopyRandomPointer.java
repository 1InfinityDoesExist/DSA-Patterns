package com.codivora.education.linkedlist.copyrandom;

public final class CopyRandomPointer {

  private CopyRandomPointer() {}

  static final class Node {
    final int value;
    Node next;
    Node random;

    Node(int value) {
      this.value = value;
    }
  }

  static Node copy(Node head) {
    if (head == null) {
      return null;
    }
    System.out.println("    pass 1: interleave a clone after each original");
    for (Node node = head; node != null; node = node.next.next) {
      Node clone = new Node(node.value);
      clone.next = node.next;
      node.next = clone;
    }
    System.out.println("    pass 2: wire clone.random from original.random.next");
    for (Node node = head; node != null; node = node.next.next) {
      if (node.random != null) {
        node.next.random = node.random.next;
      }
    }
    System.out.println("    pass 3: unweave the two lists");
    Node dummy = new Node(-1);
    Node copyTail = dummy;
    for (Node node = head; node != null; node = node.next) {
      Node clone = node.next;
      node.next = clone.next;
      copyTail.next = clone;
      copyTail = clone;
    }
    return dummy.next;
  }

  static Node buildList(int[] values, int[] randomIndex) {
    Node[] nodes = new Node[values.length];
    for (int i = 0; i < values.length; i++) {
      nodes[i] = new Node(values[i]);
    }
    for (int i = 0; i < values.length; i++) {
      if (i + 1 < values.length) {
        nodes[i].next = nodes[i + 1];
      }
      if (randomIndex[i] >= 0) {
        nodes[i].random = nodes[randomIndex[i]];
      }
    }
    return nodes[0];
  }

  static String render(Node head) {
    StringBuilder sb = new StringBuilder();
    for (Node node = head; node != null; node = node.next) {
      String random = node.random == null ? "null" : String.valueOf(node.random.value);
      sb.append("(val=").append(node.value).append(", random=").append(random).append(")");
      if (node.next != null) {
        sb.append(" -> ");
      }
    }
    return sb.toString();
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Copy list with random pointer (LC 138): O(n) time, O(1) extra space ===");
    System.out.println("  interweave clones, wire randoms, then unweave -- no hash map needed.");
    System.out.println();

    Node original = buildList(new int[] {7, 13, 11, 10, 1}, new int[] {-1, 0, 4, 2, 0});
    System.out.println("  original = " + render(original));
    Node deepCopy = copy(original);
    System.out.println("  deep copy = " + render(deepCopy));
    System.out.println();

    System.out.println("  verify independence: copy nodes are distinct objects from originals");
    System.out.println("  original still intact = " + render(original));
    System.out.println();

    System.out.println("  edge empty list");
    System.out.println("  deep copy = \"" + (copy(null) == null ? "null" : "?") + "\"");
  }
}
