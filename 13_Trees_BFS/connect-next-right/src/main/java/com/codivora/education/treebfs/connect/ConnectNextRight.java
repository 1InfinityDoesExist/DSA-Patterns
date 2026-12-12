package com.codivora.education.treebfs.connect;

public final class ConnectNextRight {

  private ConnectNextRight() {}

  static final class Node {
    final int val;
    Node left;
    Node right;
    Node next;

    Node(int val) {
      this.val = val;
    }
  }

  static Node connect(Node root) {
    Node current = root;
    while (current != null) {
      Node dummy = new Node(0);
      Node tail = dummy;
      for (Node node = current; node != null; node = node.next) {
        if (node.left != null) {
          tail.next = node.left;
          tail = tail.next;
        }
        if (node.right != null) {
          tail.next = node.right;
          tail = tail.next;
        }
      }
      current = dummy.next;
    }
    return root;
  }

  private static Node sample() {
    Node root = new Node(1);
    root.left = new Node(2);
    root.right = new Node(3);
    root.left.left = new Node(4);
    root.left.right = new Node(5);
    root.right.right = new Node(7);
    return root;
  }

  private static String chainFrom(Node levelStart) {
    StringBuilder sb = new StringBuilder();
    for (Node node = levelStart; node != null; node = node.next) {
      sb.append(node.val).append(" -> ");
    }
    sb.append("null");
    return sb.toString();
  }

  public static void main(String[] args) {
    System.out.println("=== Connect Next-Right II (LC 117): link each level, O(1) extra space ===");
    System.out.println(
        "  once a level is linked, that level IS a linked list -> walk it with one pointer.");
    System.out.println(
        "  a dummy head + tail strings the level below via tail.next = child. No queue.");
    System.out.println();

    Node root = sample();
    System.out.println("  general tree (node 3 has only a right child 7):");
    System.out.println("    1 / (2 / (4,5), 3 / (_,7))");
    connect(root);
    System.out.println();

    System.out.println("  next-pointer chains after connect:");
    System.out.println("    level 0: " + chainFrom(root));
    System.out.println("    level 1: " + chainFrom(root.left));
    System.out.println("    level 2: " + chainFrom(root.left.left));
    System.out.println();

    System.out.println(
        "  edge case: single node links to null -> " + chainFrom(connect(new Node(9))));
    System.out.println("  edge case: null tree -> " + connect(null));
  }
}
