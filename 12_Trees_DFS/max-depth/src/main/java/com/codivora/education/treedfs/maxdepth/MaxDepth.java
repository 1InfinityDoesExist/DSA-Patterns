package com.codivora.education.treedfs.maxdepth;

public final class MaxDepth {

  private MaxDepth() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static int maxDepth(TreeNode node) {
    if (node == null) {
      return 0;
    }
    int left = maxDepth(node.left);
    int right = maxDepth(node.right);
    return 1 + Math.max(left, right);
  }

  static boolean isBalanced(TreeNode root) {
    return heightOrUnbalanced(root) != -1;
  }

  private static int heightOrUnbalanced(TreeNode node) {
    if (node == null) {
      return 0;
    }
    int left = heightOrUnbalanced(node.left);
    if (left == -1) {
      return -1;
    }
    int right = heightOrUnbalanced(node.right);
    if (right == -1) {
      return -1;
    }
    if (Math.abs(left - right) > 1) {
      return -1;
    }
    return 1 + Math.max(left, right);
  }

  private static TreeNode balancedSample() {
    TreeNode root = new TreeNode(3);
    root.left = new TreeNode(9);
    root.right = new TreeNode(20);
    root.right.left = new TreeNode(15);
    root.right.right = new TreeNode(7);
    return root;
  }

  private static TreeNode skewedSample() {
    TreeNode root = new TreeNode(1);
    root.right = new TreeNode(2);
    root.right.right = new TreeNode(3);
    root.right.right.right = new TreeNode(4);
    return root;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Max Depth (LC 104) + Balanced check (LC 110): post-order, answers flow UP ===");
    System.out.println("  height(node) = 1 + max(height(left), height(right)); null = 0.");
    System.out.println(
        "  balanced uses -1 as an unbalanced sentinel so it stays a single O(n) pass.");
    System.out.println();

    TreeNode balanced = balancedSample();
    System.out.println("  balanced tree     3 / (9, 20 / (15, 7))");
    System.out.println("    maxDepth   = " + maxDepth(balanced));
    System.out.println("    isBalanced = " + isBalanced(balanced));
    System.out.println();

    TreeNode skewed = skewedSample();
    System.out.println("  skewed tree       1 -> 2 -> 3 -> 4 (all right children)");
    System.out.println("    maxDepth   = " + maxDepth(skewed));
    System.out.println("    isBalanced = " + isBalanced(skewed));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    null tree   -> maxDepth " + maxDepth(null) + ", balanced " + isBalanced(null));
    System.out.println("    single node -> maxDepth " + maxDepth(new TreeNode(1)));
  }
}
