package com.codivora.education.bst.successor;

public final class InorderSuccessor {

  private InorderSuccessor() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static TreeNode successor(TreeNode root, int target) {
    TreeNode candidate = null;
    TreeNode node = root;
    while (node != null) {
      if (target < node.val) {
        candidate = node;
        node = node.left;
      } else {
        node = node.right;
      }
    }
    return candidate;
  }

  static TreeNode predecessor(TreeNode root, int target) {
    TreeNode candidate = null;
    TreeNode node = root;
    while (node != null) {
      if (target > node.val) {
        candidate = node;
        node = node.right;
      } else {
        node = node.left;
      }
    }
    return candidate;
  }

  private static TreeNode build(int... values) {
    TreeNode root = null;
    for (int value : values) {
      root = insert(root, value);
    }
    return root;
  }

  private static TreeNode insert(TreeNode node, int value) {
    if (node == null) {
      return new TreeNode(value);
    }
    if (value < node.val) {
      node.left = insert(node.left, value);
    } else if (value > node.val) {
      node.right = insert(node.right, value);
    }
    return node;
  }

  private static String show(TreeNode node) {
    return node == null ? "none" : Integer.toString(node.val);
  }

  public static void main(String[] args) {
    System.out.println("=== Inorder Successor / Predecessor (LC 285): O(h) walk, no traversal ===");
    System.out.println(
        "  successor of x = deepest ancestor still greater than x (last left turn).");
    System.out.println(
        "  predecessor of x = deepest ancestor still smaller than x (last right turn).");
    System.out.println();

    TreeNode root = build(8, 4, 12, 2, 6, 10, 14);
    System.out.println("  tree keys sorted: 2 4 6 8 10 12 14");
    System.out.println();

    int[] targets = {8, 6, 2, 14, 10};
    for (int target : targets) {
      System.out.printf(
          "    node %2d -> successor %-4s predecessor %-4s%n",
          target, show(successor(root, target)), show(predecessor(root, target)));
    }
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    successor of max key 14   -> " + show(successor(root, 14)));
    System.out.println("    predecessor of min key 2  -> " + show(predecessor(root, 2)));
    System.out.println("    successor of absent key 5 -> " + show(successor(root, 5)));
  }
}
