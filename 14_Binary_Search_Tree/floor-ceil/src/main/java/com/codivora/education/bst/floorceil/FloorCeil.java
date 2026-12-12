package com.codivora.education.bst.floorceil;

public final class FloorCeil {

  private FloorCeil() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static Integer floor(TreeNode root, int target) {
    Integer best = null;
    TreeNode node = root;
    while (node != null) {
      if (node.val == target) {
        return target;
      }
      if (node.val < target) {
        best = node.val;
        node = node.right;
      } else {
        node = node.left;
      }
    }
    return best;
  }

  static Integer ceil(TreeNode root, int target) {
    Integer best = null;
    TreeNode node = root;
    while (node != null) {
      if (node.val == target) {
        return target;
      }
      if (node.val > target) {
        best = node.val;
        node = node.left;
      } else {
        node = node.right;
      }
    }
    return best;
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

  private static String show(Integer value) {
    return value == null ? "none" : value.toString();
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Floor / Ceil in a BST: walk down keeping the closest candidate -> O(h) ===");
    System.out.println(
        "  floor(x) = largest key <= x: on a smaller node, remember it and go right.");
    System.out.println(
        "  ceil(x)  = smallest key >= x: on a larger node, remember it and go left.");
    System.out.println();

    TreeNode root = build(8, 4, 12, 2, 6, 10, 14);
    System.out.println("  tree keys sorted: 2 4 6 8 10 12 14");
    System.out.println();

    int[] targets = {9, 8, 5, 1, 15};
    for (int target : targets) {
      System.out.printf(
          "    target %2d -> floor %-4s ceil %-4s%n",
          target, show(floor(root, target)), show(ceil(root, target)));
    }
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    below all keys: floor(1) = "
            + show(floor(root, 1))
            + ", ceil(1) = "
            + show(ceil(root, 1)));
    System.out.println(
        "    above all keys: floor(15) = "
            + show(floor(root, 15))
            + ", ceil(15) = "
            + show(ceil(root, 15)));
    System.out.println(
        "    exact match:    floor(8) = "
            + show(floor(root, 8))
            + ", ceil(8) = "
            + show(ceil(root, 8)));
  }
}
