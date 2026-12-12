package com.codivora.education.bst.rangesum;

public final class RangeSum {

  private RangeSum() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static int rangeSumBst(TreeNode node, int low, int high) {
    if (node == null) {
      return 0;
    }
    if (node.val < low) {
      System.out.printf("    %d < %d -> prune LEFT subtree, go right only%n", node.val, low);
      return rangeSumBst(node.right, low, high);
    }
    if (node.val > high) {
      System.out.printf("    %d > %d -> prune RIGHT subtree, go left only%n", node.val, high);
      return rangeSumBst(node.left, low, high);
    }
    System.out.printf("    %d in [%d, %d] -> count it, recurse both sides%n", node.val, low, high);
    return node.val + rangeSumBst(node.left, low, high) + rangeSumBst(node.right, low, high);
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

  public static void main(String[] args) {
    System.out.println(
        "=== Range Sum of BST (LC 938): the property lets you PRUNE whole subtrees ===");
    System.out.println("  node < low  -> the entire left subtree is also < low, skip it.");
    System.out.println("  node > high -> the entire right subtree is also > high, skip it.");
    System.out.println();

    TreeNode root = build(10, 5, 15, 3, 7, 13, 18, 1, 6);
    System.out.println("  tree keys sorted: 1 3 5 6 7 10 13 15 18");
    System.out.println();

    int low = 6;
    int high = 15;
    System.out.printf("  rangeSum[%d, %d] trace:%n", low, high);
    int sum = rangeSumBst(root, low, high);
    System.out.println("  sum = " + sum + "  (6 + 7 + 10 + 13 + 15)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    full range [1,18]  = " + rangeSumBst(root, 1, 18));
    System.out.println("    empty range [20,30] = " + rangeSumBst(root, 20, 30));
    System.out.println("    single value [10,10] = " + rangeSumBst(root, 10, 10));
  }
}
